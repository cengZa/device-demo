package com.cengza.menjin.service;

import co.elastic.clients.elasticsearch.ElasticsearchClient;
import co.elastic.clients.elasticsearch._types.FieldValue;
import co.elastic.clients.elasticsearch._types.aggregations.StringTermsBucket;
import co.elastic.clients.elasticsearch.core.IndexResponse;
import co.elastic.clients.elasticsearch.core.SearchResponse;
import co.elastic.clients.elasticsearch.core.search.Hit;
import com.cengza.menjin.model.DeviceEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class EsLogService {
    private final ElasticsearchClient es;

    public String indexAccess(DeviceEvent ev) throws IOException {
        IndexResponse resp = es.index(i -> i.index("device-access")
                .id(ev.deviceId() + "-" + ev.ts().toEpochMilli())
                .document(ev));
        return resp.id();
    }

    public List<DeviceEvent> fuzzyByUserId(String userLike) throws IOException {
        SearchResponse<DeviceEvent> res = es.search(s -> s
                        .index("device-access")
                        .query(q -> q.wildcard(w -> w.field("userId").value("*"+userLike+"*"))),
                DeviceEvent.class);
        return res.hits().hits().stream().map(Hit::source).toList();
    }

    public Map<FieldValue, Long> aggByAction() throws IOException {
        var res = es.search(s -> s.index("device-access").size(0)
                .aggregations("by_action",
                        a -> a.terms(t -> t.field("action.keyword"))), Void.class);
        return res.aggregations().get("by_action").sterms().buckets().array().stream()
                .collect(Collectors.toMap(StringTermsBucket::key, StringTermsBucket::docCount));
    }

}
