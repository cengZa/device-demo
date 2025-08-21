package com.cengza.menjin.mapper;

import com.cengza.menjin.model.Device;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface DeviceMapper {

    @Select("SELECT * FROM device WHERE id = #{id}")
    Device findById(Long id);

    @Update("UPDATE device SET name = #{name}, location = #{location} WHERE id = #{id}")
    int updateById(Device d);

    @Select("SELECT COUNT(*) FROM device")
    int countAll();

    @Select("SELECT id, name, location FROM device ORDER BY id LIMIT #{limit} OFFSET #{offset}")
    List<Device> findPage(@Param("offset") int offset, @Param("limit") int limit);

}
