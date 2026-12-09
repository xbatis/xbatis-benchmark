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

package orm.benchmark.flex;


import com.mybatisflex.core.paginate.Page;
import com.mybatisflex.core.query.QueryTable;
import com.mybatisflex.core.query.QueryWrapper;
import com.mybatisflex.core.table.TableInfo;
import com.mybatisflex.core.table.TableInfoFactory;
import org.apache.ibatis.session.SqlSession;
import orm.benchmark.TestMethod;
import orm.benchmark.flex.mapper.FlexSysUserMapper;
import orm.benchmark.model.SysUser;
import orm.benchmark.vo.SysUserVo;

import java.io.Serializable;
import java.util.List;

public class FlexTest implements TestMethod<Page<SysUser>, Object> {

    SqlSession getSqlSession() {
        return Init.getSqlSession();
    }

    FlexSysUserMapper getMapper(SqlSession sqlSession) {
        return sqlSession.getMapper(FlexSysUserMapper.class);
    }


    @Override
    public Object getById(Serializable id) {
        try (SqlSession sqlSession = getSqlSession()) {
            TableInfo tableInfo = TableInfoFactory.ofEntityClass(SysUser.class);
            return getMapper(sqlSession).selectOneByQuery(QueryWrapper.create()
                    .select(tableInfo.getDefaultQueryColumn())
                    .from(SysUser.class)
                    .and(SysUser::getId)
                    .eq(id));
        }
//        TableInfo tableInfo = TableInfoFactory.ofEntityClass(SysUser.class);
//        return QueryWrapper.create()
//                .select(new ArrayList<>(tableInfo.getDefaultQueryColumn()))
//                .from(SysUser.class)
//                .and(SysUser::getId)
//                .eq(id)
//                .toSQL();
    }

    @Override
    public Page<SysUser> paging(String username, int page, int size) {
        try (SqlSession sqlSession = getSqlSession()) {
            QueryWrapper qw = new QueryWrapper();
            qw.select(SysUser::getId, SysUser::getUsername);
            qw.like(SysUser::getUsername, username);
            return getMapper(sqlSession).paginate(Page.of(page, size), qw);
        }
    }

    @Override
    public Object count(String username) {
        try (SqlSession sqlSession = getSqlSession()) {
            QueryWrapper qw = new QueryWrapper();
            qw.eq(SysUser::getUsername, username);
            return getMapper(sqlSession).selectCountByQuery(qw);
        }
    }

    @Override
    public List list() {
        try (SqlSession sqlSession = getSqlSession()) {
            QueryWrapper qw = new QueryWrapper();
            qw.select(SysUser::getId, SysUser::getUsername, SysUser::getNickname, SysUser::getEmail, SysUser::getCreateTime
                    , SysUser::getCode1, SysUser::getCode2, SysUser::getCode3, SysUser::getCode4, SysUser::getCode5, SysUser::getCode6
                    , SysUser::getCode7, SysUser::getCode8, SysUser::getCode9, SysUser::getCode10, SysUser::getCode11, SysUser::getCode12, SysUser::getCode13);
            qw.limit(20);
            return getMapper(sqlSession)
                    .selectListByQuery(qw)
                    ;
        }
    }

    @Override
    public List list300() {
        try (SqlSession sqlSession = getSqlSession()) {
            QueryWrapper qw = new QueryWrapper();
            qw.select(SysUser::getId, SysUser::getUsername, SysUser::getNickname, SysUser::getEmail, SysUser::getCreateTime
                    , SysUser::getCode1, SysUser::getCode2, SysUser::getCode3, SysUser::getCode4, SysUser::getCode5, SysUser::getCode6
                    , SysUser::getCode7, SysUser::getCode8, SysUser::getCode9, SysUser::getCode10, SysUser::getCode11, SysUser::getCode12, SysUser::getCode13);
            qw.limit(300);
            return getMapper(sqlSession)
                    .selectListByQuery(qw)
                    ;
        }
    }

    @Override
    public List join() {
        try (SqlSession sqlSession = getSqlSession()) {
            QueryWrapper qw = new QueryWrapper();
            qw.select(SysUser::getId, SysUser::getUsername, SysUser::getNickname, SysUser::getEmail, SysUser::getCreateTime
                    , SysUser::getCode1, SysUser::getCode2, SysUser::getCode3, SysUser::getCode4, SysUser::getCode5, SysUser::getCode6
                    , SysUser::getCode7, SysUser::getCode8, SysUser::getCode9, SysUser::getCode10, SysUser::getCode11, SysUser::getCode12, SysUser::getCode13);
            qw.select("t2.username as username2");
            qw.from(SysUser.class);
            qw.as("t");
            qw.join(new QueryTable("sys_user").as("t2")).on("t.id=t2.id");
            qw.limit(20);
            return getMapper(sqlSession)
                    .selectListByQueryAs(qw, SysUserVo.class)
                    ;
        }
    }
}
