application
├── common                # 应用层通用公共类
│   ├── exception         # 应用自定义异常
│   ├── validator         # 参数校验工具
│   └── util              # 工具类
├── event                 # 应用事件相关
│   ├── publisher         # 事件发布器
│   └── listener          # 应用事件监听
├── user                  # 用户聚合（一个聚合一个包）
│   ├── dto               # 入参命令、出参结果
│   │   ├── cmd           # 命令对象（新增/修改指令）
│   │   └── result        # 查询返回DTO
│   ├── convert           # DTO ↔ 领域实体 转换器
│   └── service           # 应用服务（ApplicationService）
├── order                 # 订单聚合示例（后续扩展用）
│   ├── dto
│   │   ├── cmd
│   │   └── result
│   ├── convert
│   └── service
└── facade                # 可选：复杂场景门面服务（聚合多个应用服务）