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


import com.mybatisflex.core.datasource.FlexDataSource;
import com.mybatisflex.core.mybatis.FlexConfiguration;
import com.mybatisflex.core.query.QueryColumn;
import com.mybatisflex.core.query.QueryWrapper;
import com.mybatisflex.core.util.LambdaUtil;
import org.apache.ibatis.mapping.Environment;
import org.apache.ibatis.session.Configuration;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.apache.ibatis.session.SqlSessionFactoryBuilder;
import org.apache.ibatis.transaction.jdbc.JdbcTransactionFactory;
import orm.benchmark.datasource.DataSourceFactory;
import orm.benchmark.flex.mapper.FlexSysUserMapper;
import orm.benchmark.model.SysUser;


public class Init {

    private static SqlSessionFactory sqlSessionFactory;

    static {
        init();
    }

    public static void init() {
        if (sqlSessionFactory != null) {
            return;
        }
        FlexDataSource flexDataSource = new FlexDataSource("test", DataSourceFactory.getDataSource());
        Environment environment = new Environment("test", new JdbcTransactionFactory(), flexDataSource);
        Configuration configuration = new FlexConfiguration(environment);
        //configuration.setLogImpl(StdOutImpl.class);
        configuration.addMapper(FlexSysUserMapper.class);
        sqlSessionFactory = new SqlSessionFactoryBuilder()
                .build(configuration);
    }

    public static SqlSession getSqlSession() {
        return sqlSessionFactory.openSession();
    }

    public static void main(String[] args) {

        QueryColumn userId1 = LambdaUtil.getQueryColumn(SysUser::getId).clone();
        userId1.getTable().as("aa");

        QueryColumn userId2 = LambdaUtil.getQueryColumn(SysUser::getId).clone();
        userId2.getTable().as("bb");

        QueryWrapper queryWrapper = QueryWrapper.create()
                .from(SysUser.class)
                .leftJoin(userId1.getTable())
                .on(userId1.eq(LambdaUtil.getQueryColumn(SysUser::getId)))
                .leftJoin(userId2.getTable())
                .on(userId2.eq(userId1));


        System.out.println(queryWrapper.toSQL());
    }
}
