### application.yml文件配置内容

```yaml
server:
  port: 9000
  servlet:
    context-path: /
    session:
      timeout: 30m
      cookie:
        secure: true
        http-only: true
        same-site: strict
#  SSL配置（生产环境需要）
#  ssl:
#    enabled: true
#    key-store: classpath:keystore.jks
#    key-store-password: changeit
#    key-password: changeit
spring:
  datasource:
    driver-class-name: com.mysql.cj.jdbc.Driver
    url: jdbc:mysql://${DB_HOST:192.168.10.9}:${DB_PORT:3306}/${DB_NAME:db_uac}?serverTimezone=Asia/Shanghai&characterEncoding=utf8
    username: ${DB_USER:root}
    password: ${DB_PWD:123456}
    hikari:
      maximum-pool-size: 20
      minimum-idle: 5
      connection-timeout: 30000
      idle-timeout: 600000
      max-lifetime: 1800000
#    tomcat:
#      # 获取连接超时时间
#      max-wait: 3000
#      # 超时时间(以秒数为单位)
#      remove-abandoned-timeout: 180
#      # 连接有效性检测时间
#      time-between-eviction-runs-millis: 600000
#      # 连接在池中最小生存的时间
#      min-evictable-idle-time-millis: 30000
#      # 指明连接是否被空闲连接回收器(如果有)进行检验.如果检测失败,则连接将被从池中去除
#      test-while-idle: true
#      # 指明是否在从池中取出连接前进行检验,如果检验失败, 则从池中去除连接并尝试取出另一个
#      test-on-borrow: true
#      # 是否在归还到池中前进行检验
#      test-on-return: false
#      # 检测连接是否有效
#      validation-query: select 1
  jpa:
    database-platform: org.hibernate.dialect.MySQL8Dialect
    hibernate:
      ddl-auto: update
    open-in-view: true
    properties:
      hibernate:
        dialect: org.hibernate.dialect.MySQLDialect
        format_sql: true
        jdbc:
          batch_size: 20
        order_updates: true
    show-sql: true



```