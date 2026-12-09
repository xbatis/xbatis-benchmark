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

package orm.benchmark.plus;


import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.support.ColumnCache;
import com.baomidou.mybatisplus.core.toolkit.support.SFunction;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.session.SqlSession;
import orm.benchmark.TestMethod;
import orm.benchmark.model.SysUser;
import orm.benchmark.plus.mapper.PlusSysUserMapper;

import java.io.Serializable;
import java.util.List;

public class PlusTest implements TestMethod<IPage<SysUser>, SysUser> {

    SqlSession getSqlSession() {
        return Init.getSqlSession();
    }

    PlusSysUserMapper getMapper(SqlSession sqlSession) {
        return sqlSession.getMapper(PlusSysUserMapper.class);
    }

    @Override
    public SysUser getById(Serializable id) {
        try (SqlSession sqlSession = getSqlSession()) {
            return getMapper(sqlSession).selectById(id);
        }
    }

    @Override
    public IPage<SysUser> paging(String username, int page, int size) {
        try (SqlSession sqlSession = getSqlSession()) {
            LambdaQueryWrapper<SysUser> qw = new LambdaQueryWrapper<>();
            qw.select(SysUser::getId, SysUser::getUsername);
            qw.like(SysUser::getUsername, username);
            return getMapper(sqlSession).selectPage(Page.of(page, size), qw);
        }
    }

    @Override
    public Object count(String username) {
        try (SqlSession sqlSession = getSqlSession()) {
            LambdaQueryWrapper<SysUser> qw = new LambdaQueryWrapper<>();
            qw.eq(SysUser::getUsername, username);
            return getMapper(sqlSession).selectCount(qw);
        }
    }

    @Override
    public List<SysUser> list() {
        try (SqlSession sqlSession = getSqlSession()) {
            LambdaQueryWrapper<SysUser> qw = new LambdaQueryWrapper<>();
            qw.select(SysUser::getId, SysUser::getUsername, SysUser::getNickname, SysUser::getEmail, SysUser::getCreateTime
                    , SysUser::getCode1, SysUser::getCode2, SysUser::getCode3, SysUser::getCode4, SysUser::getCode5, SysUser::getCode6
                    , SysUser::getCode7, SysUser::getCode8, SysUser::getCode9, SysUser::getCode10, SysUser::getCode11, SysUser::getCode12, SysUser::getCode13);
            qw.last("limit 20");
            return getMapper(sqlSession).selectList(qw);
        }
    }

    @Override
    public List<SysUser> list300() {
        try (SqlSession sqlSession = getSqlSession()) {
            LambdaQueryWrapper<SysUser> qw = new LambdaQueryWrapper<>();
            qw.select(SysUser::getId, SysUser::getUsername, SysUser::getNickname, SysUser::getEmail, SysUser::getCreateTime
                    , SysUser::getCode1, SysUser::getCode2, SysUser::getCode3, SysUser::getCode4, SysUser::getCode5, SysUser::getCode6
                    , SysUser::getCode7, SysUser::getCode8, SysUser::getCode9, SysUser::getCode10, SysUser::getCode11, SysUser::getCode12, SysUser::getCode13);
            qw.last("limit 300");
            return getMapper(sqlSession).selectList(qw);
        }
    }

    @Override
    public List join() {
        try (SqlSession sqlSession = getSqlSession()) {
            LambdaQueryWrapper<SysUser> qw = new LambdaQueryWrapper() {
                protected String columnToString(SFunction column, boolean onlyColumn) {
                    ColumnCache cache = getColumnCache(column);
                    return "t." + (onlyColumn ? cache.getColumn() : cache.getColumnSelect());
                }
            };
            qw.select(SysUser::getId, SysUser::getUsername, SysUser::getNickname, SysUser::getEmail, SysUser::getCreateTime
                    , SysUser::getCode1, SysUser::getCode2, SysUser::getCode3, SysUser::getCode4, SysUser::getCode5, SysUser::getCode6
                    , SysUser::getCode7, SysUser::getCode8, SysUser::getCode9, SysUser::getCode10, SysUser::getCode11, SysUser::getCode12, SysUser::getCode13);
            qw.last(" t join sys_user t2 on t.id=t2.id  limit 20");
            return getMapper(sqlSession).selectList(qw);
        }
    }
}
