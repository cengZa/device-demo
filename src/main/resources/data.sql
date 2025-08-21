INSERT INTO device (id, name) VALUES
  (1, 'Gate-A1'),
  (2, 'Gate-B2')
ON DUPLICATE KEY UPDATE name=VALUES(name);
