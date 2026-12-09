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

package orm.benchmark.xbatis;

import cn.xbatis.core.mybatis.mapper.context.Pager;
import cn.xbatis.core.sql.executor.chain.QueryChain;
import org.apache.ibatis.session.SqlSession;
import orm.benchmark.TestMethod;
import orm.benchmark.model.SysUser;
import orm.benchmark.vo.SysUserVo;
import orm.benchmark.xbatis.mapper.XbatisSysUserMapper;

import java.io.Serializable;
import java.util.List;

public class XbatisTest implements TestMethod<Object, Object> {

    SqlSession getSqlSession() {
        return Init.getSqlSession();
    }

    XbatisSysUserMapper getMapper(SqlSession sqlSession) {
        return sqlSession.getMapper(XbatisSysUserMapper.class);
    }

    @Override
    public Object getById(Serializable id) {
        try (SqlSession sqlSession = getSqlSession()) {
            return getMapper(sqlSession).getById(id);
        }
    }

    @Override
    public Object paging(String username, int page, int size) {
        try (SqlSession sqlSession = getSqlSession()) {
            return QueryChain.of(getMapper(sqlSession))
                    .select(SysUser::getId, SysUser::getUsername)
                    .like(SysUser::getUsername, username)
                    .paging(Pager.of(page, size));
        }
    }

    @Override
    public List list() {
        try (SqlSession sqlSession = getSqlSession()) {
            return QueryChain.of(getMapper(sqlSession))
                    .select(SysUser::getId, SysUser::getUsername, SysUser::getNickname, SysUser::getEmail, SysUser::getCreateTime
                            , SysUser::getCode1, SysUser::getCode2, SysUser::getCode3, SysUser::getCode4, SysUser::getCode5, SysUser::getCode6
                            , SysUser::getCode7, SysUser::getCode8, SysUser::getCode9, SysUser::getCode10, SysUser::getCode11, SysUser::getCode12, SysUser::getCode13)
                    .from(SysUser.class)
                    .limit(20)
                    .list();
        }
    }

    @Override
    public List list300() {
        try (SqlSession sqlSession = getSqlSession()) {
            return QueryChain.of(getMapper(sqlSession))
                    .select(SysUser::getId, SysUser::getUsername, SysUser::getNickname, SysUser::getEmail, SysUser::getCreateTime
                            , SysUser::getCode1, SysUser::getCode2, SysUser::getCode3, SysUser::getCode4, SysUser::getCode5, SysUser::getCode6
                            , SysUser::getCode7, SysUser::getCode8, SysUser::getCode9, SysUser::getCode10, SysUser::getCode11, SysUser::getCode12, SysUser::getCode13)
                    .from(SysUser.class)
                    .limit(300)
                    .list();
        }
    }

    @Override
    public List join() {
        try (SqlSession sqlSession = getSqlSession()) {
            return QueryChain.of(getMapper(sqlSession))
                    .from(SysUser.class)
                    .join(SysUser::getId, 1, SysUser::getId, 2)
                    .limit(20)
                    .optimizeOptions(o -> o.disableAll())
                    .returnType(SysUserVo.class)
                    .list();

//            return getMapper(sqlSession).selectList(SysUser.class,"select t.id,t.username,t.nickname,t.email,t.create_time,t.code1,t.code2,t.code3,t.code4,t.code5,t.code6,t.code7,t.code8,t.code9,t.code10,t.code11,t.code12,t.code13 ,t2.username as username2 from sys_user t join sys_user t2 on t.id=t2.id limit ?",300);
        }
    }

    @Override
    public Object count(String username) {
        try (SqlSession sqlSession = getSqlSession()) {
            return QueryChain.of(getMapper(sqlSession))
                    .eq(SysUser::getUsername, username)
                    .count();
        }
    }

}
