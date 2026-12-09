/*
 *  Copyright (c) 2024-2026, Ai东 (abc-127@live.cn) xbatis.
 *
 *  Licensed under the Apache License, Version 2.0 (the "License").
 *  you may not use this file except in compliance with the License.
 *  You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 *  Unless required by applicable law or agreed to in writing, software distributed under the License is distributed on an "AS IS" BASIS,WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 *  See the License for the specific language governing permissions and limitations under the License.
 *
 */

create table sys_user
(
    id          int primary key auto_increment,
    username    varchar(32)  not null,
    password    varchar(64)  not null,
    nickname    varchar(100) not null,
    email       varchar(64)  not null,
    create_time date         not null,

    code1       varchar(100),
    code2       varchar(100),
    code3       varchar(100),
    code4       varchar(100),
    code5       varchar(100),
    code6       varchar(100),
    code7       varchar(100),
    code8       varchar(100),
    code9       varchar(100),
    code10      varchar(100),
    code11      varchar(100),
    code12      varchar(100),
    code13      varchar(100)
);