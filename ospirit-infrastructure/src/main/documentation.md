infrastructure
├── config                # Spring配置类、Bean注册、Mybatis配置、Redis配置
├── persistence           # 持久化相关（数据库核心）
│   ├── converter         # DO ↔ 领域实体 转换类
│   ├── mapper            # Mybatis/Mybatis-Plus Mapper接口
│   ├── po                # 数据库映射对象（数据库表实体DO）
│   └── repository        # 仓储实现类（实现 domain 里的 Repository 接口）
├── redis                 # Redis 操作实现、Redis仓储
├── mq                    # 消息队列（RocketMQ/RabbitMQ/Kafka）生产者、消费者
├── external              # 第三方外部接口调用（支付、短信、HTTP接口）
│   ├── dto               # 第三方入参出参
│   ├── client            # Feign/HTTP客户端
│   └── impl              # 外部接口适配实现
├── common                # 基础设施通用工具、异常、常量
└── event                 # 领域事件持久化、事件发送实现