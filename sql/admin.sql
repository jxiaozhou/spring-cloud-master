DROP TABLE IF EXISTS `code_column`;
CREATE TABLE `code_column`
(
    `id`          bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'ID',
    `table_name`  varchar(180) DEFAULT NULL COMMENT '表名',
    `column_name` varchar(255) DEFAULT NULL COMMENT '数据库字段名称',
    `column_type` varchar(255) DEFAULT NULL COMMENT '数据库字段类型',
    `dict_name`   varchar(255) DEFAULT NULL COMMENT '字典名称',
    `extra`       varchar(255) DEFAULT NULL COMMENT '字段额外的参数',
    `form_show`   bit(1)       DEFAULT NULL COMMENT '是否表单显示',
    `form_type`   varchar(255) DEFAULT NULL COMMENT '表单类型',
    `key_type`    varchar(255) DEFAULT NULL COMMENT '数据库字段键类型',
    `list_show`   bit(1)       DEFAULT NULL COMMENT '是否在列表显示',
    `not_null`    bit(1)       DEFAULT NULL COMMENT '是否为空',
    `query_type`  varchar(255) DEFAULT NULL COMMENT '查询类型',
    `remark`      varchar(255) DEFAULT NULL COMMENT '描述',
    PRIMARY KEY (`id`) USING BTREE,
    KEY `idx_table_name` (`table_name`)
) ENGINE = InnoDB
  AUTO_INCREMENT = 261
  DEFAULT CHARSET = utf8mb4
  COLLATE = utf8mb4_general_ci
  ROW_FORMAT = COMPACT COMMENT ='代码生成字段信息存储';

DROP TABLE IF EXISTS `code_config`;
CREATE TABLE `code_config`
(
    `id`          bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'ID',
    `table_name`  varchar(255) DEFAULT NULL COMMENT '表名',
    `author`      varchar(255) DEFAULT NULL COMMENT '作者',
    `cover`       bit(1)       DEFAULT NULL COMMENT '是否覆盖',
    `module_name` varchar(255) DEFAULT NULL COMMENT '模块名称',
    `pack`        varchar(255) DEFAULT NULL COMMENT '至于哪个包下',
    `path`        varchar(255) DEFAULT NULL COMMENT '前端代码生成的路径',
    `api_path`    varchar(255) DEFAULT NULL COMMENT '前端Api文件路径',
    `prefix`      varchar(255) DEFAULT NULL COMMENT '表前缀',
    `api_alias`   varchar(255) DEFAULT NULL COMMENT '接口名称',
    PRIMARY KEY (`id`) USING BTREE,
    KEY `idx_table_name` (`table_name`(100))
) ENGINE = InnoDB
  AUTO_INCREMENT = 10
  DEFAULT CHARSET = utf8mb4
  COLLATE = utf8mb4_general_ci
  ROW_FORMAT = COMPACT COMMENT ='代码生成器配置';

DROP TABLE IF EXISTS `mnt_app`;
CREATE TABLE `mnt_app`
(
    `id`            bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'ID',
    `name`          varchar(255)  DEFAULT NULL COMMENT '应用名称',
    `upload_path`   varchar(255)  DEFAULT NULL COMMENT '上传目录',
    `deploy_path`   varchar(255)  DEFAULT NULL COMMENT '部署路径',
    `backup_path`   varchar(255)  DEFAULT NULL COMMENT '备份路径',
    `port`          int(255)      DEFAULT NULL COMMENT '应用端口',
    `start_script`  varchar(4000) DEFAULT NULL COMMENT '启动脚本',
    `deploy_script` varchar(4000) DEFAULT NULL COMMENT '部署脚本',
    `create_by`     varchar(255)  DEFAULT NULL COMMENT '创建者',
    `update_by`     varchar(255)  DEFAULT NULL COMMENT '更新者',
    `create_time`   datetime      DEFAULT NULL COMMENT '创建日期',
    `update_time`   datetime      DEFAULT NULL COMMENT '更新时间',
    PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4
  COLLATE = utf8mb4_general_ci
  ROW_FORMAT = COMPACT COMMENT ='应用管理';

DROP TABLE IF EXISTS `mnt_database`;
CREATE TABLE `mnt_database`
(
    `id`          varchar(50)  NOT NULL COMMENT 'ID',
    `name`        varchar(255) NOT NULL COMMENT '名称',
    `jdbc_url`    varchar(255) NOT NULL COMMENT 'jdbc连接',
    `user_name`   varchar(255) NOT NULL COMMENT '账号',
    `pwd`         varchar(255) NOT NULL COMMENT '密码',
    `create_by`   varchar(255) DEFAULT NULL COMMENT '创建者',
    `update_by`   varchar(255) DEFAULT NULL COMMENT '更新者',
    `create_time` datetime     DEFAULT NULL COMMENT '创建时间',
    `update_time` datetime     DEFAULT NULL COMMENT '更新时间',
    PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4
  COLLATE = utf8mb4_general_ci
  ROW_FORMAT = COMPACT COMMENT ='数据库管理';

DROP TABLE IF EXISTS `mnt_deploy`;
CREATE TABLE `mnt_deploy`
(
    `id`          bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'ID',
    `app_id`      bigint(20)   DEFAULT NULL COMMENT '应用编号',
    `create_by`   varchar(255) DEFAULT NULL COMMENT '创建者',
    `update_by`   varchar(255) DEFAULT NULL COMMENT '更新者',
    `create_time` datetime     DEFAULT NULL,
    `update_time` datetime     DEFAULT NULL COMMENT '更新时间',
    PRIMARY KEY (`id`) USING BTREE,
    KEY `idx_app_id` (`app_id`) USING BTREE
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4
  COLLATE = utf8mb4_general_ci
  ROW_FORMAT = COMPACT COMMENT ='部署管理';

DROP TABLE IF EXISTS `mnt_deploy_history`;
CREATE TABLE `mnt_deploy_history`
(
    `id`          varchar(50)  NOT NULL COMMENT 'ID',
    `app_name`    varchar(255) NOT NULL COMMENT '应用名称',
    `deploy_date` datetime     NOT NULL COMMENT '部署日期',
    `deploy_user` varchar(50)  NOT NULL COMMENT '部署用户',
    `ip`          varchar(20)  NOT NULL COMMENT '服务器IP',
    `deploy_id`   bigint(20) DEFAULT NULL COMMENT '部署编号',
    PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4
  COLLATE = utf8mb4_general_ci
  ROW_FORMAT = COMPACT COMMENT ='部署历史管理';

DROP TABLE IF EXISTS `mnt_deploy_server`;
CREATE TABLE `mnt_deploy_server`
(
    `id` bigint(20) NOT NULL COMMENT '部署ID',
    `server_id` bigint(20) NOT NULL COMMENT '服务ID',
    PRIMARY KEY (`id`, `server_id`) USING BTREE,
    KEY `idx_deploy_id` (`id`),
    KEY `idx_server_id` (`server_id`)
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4
  COLLATE = utf8mb4_general_ci
  ROW_FORMAT = COMPACT COMMENT ='应用与服务器关联';

DROP TABLE IF EXISTS `mnt_server`;
CREATE TABLE `mnt_server` (
                              `server_id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'ID',
                              `account` varchar(50) DEFAULT NULL COMMENT '账号',
                              `ip` varchar(20) DEFAULT NULL COMMENT 'IP地址',
                              `name` varchar(100) DEFAULT NULL COMMENT '名称',
                              `password` varchar(100) DEFAULT NULL COMMENT '密码',
                              `port` int(11) DEFAULT NULL COMMENT '端口',
                              `create_by` varchar(255) DEFAULT NULL COMMENT '创建者',
                              `update_by` varchar(255) DEFAULT NULL COMMENT '更新者',
                              `create_time` datetime DEFAULT NULL COMMENT '创建时间',
                              `update_time` datetime DEFAULT NULL COMMENT '更新时间',
                              PRIMARY KEY (`server_id`) USING BTREE,
                              KEY `idx_ip` (`ip`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci ROW_FORMAT=COMPACT COMMENT='服务器管理';


