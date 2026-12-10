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
import orm.benchmark.model.table.SysUserTableDef;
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

            return getMapper(sqlSession).selectOneByQuery(QueryWrapper.create()
                    .select(SysUserTableDef.SYS_USER.DEFAULT_COLUMNS)
                    .from(SysUserTableDef.SYS_USER)
                    .and(SysUserTableDef.SYS_USER.ID.eq(id))
                    );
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
            qw.select(SysUserTableDef.SYS_USER.ID, SysUserTableDef.SYS_USER.USERNAME);
            qw.and(SysUserTableDef.SYS_USER.USERNAME.like(username));
            return getMapper(sqlSession).paginate(Page.of(page, size), qw);
        }
    }

    @Override
    public Object count(String username) {
        try (SqlSession sqlSession = getSqlSession()) {
            QueryWrapper qw = new QueryWrapper();
            qw.select(SysUserTableDef.SYS_USER.ID, SysUserTableDef.SYS_USER.USERNAME);
            qw.and(SysUserTableDef.SYS_USER.USERNAME.eq(username));
            return getMapper(sqlSession).selectCountByQuery(qw);
        }
    }

    @Override
    public List list() {
        try (SqlSession sqlSession = getSqlSession()) {
            QueryWrapper qw = new QueryWrapper();
            qw.select(SysUserTableDef.SYS_USER.DEFAULT_COLUMNS);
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
            qw.select(SysUserTableDef.SYS_USER.DEFAULT_COLUMNS);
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
            SysUserTableDef t = SysUserTableDef.SYS_USER.as("t");
            SysUserTableDef t2 = SysUserTableDef.SYS_USER.as("t2");

            qw.select(t.DEFAULT_COLUMNS);
            qw.select(t2.USERNAME.as("username2"));

            qw.from(t);
            qw.join(t2).on(t.ID.eq(t2.ID));

            qw.limit(20);
            return getMapper(sqlSession)
                    .selectListByQueryAs(qw, SysUserVo.class)
                    ;
        }
    }
}
