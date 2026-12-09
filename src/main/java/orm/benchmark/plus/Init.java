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


import com.baomidou.mybatisplus.core.MybatisConfiguration;
import com.baomidou.mybatisplus.extension.plugins.MybatisPlusInterceptor;
import com.baomidou.mybatisplus.extension.plugins.inner.PaginationInnerInterceptor;
import org.apache.ibatis.mapping.Environment;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.apache.ibatis.session.SqlSessionFactoryBuilder;
import org.apache.ibatis.transaction.jdbc.JdbcTransactionFactory;
import orm.benchmark.datasource.DataSourceFactory;
import orm.benchmark.plus.mapper.PlusSysUserMapper;


public class Init {

    private static SqlSessionFactory sqlSessionFactory;

    static {
        init();
    }

    public static void init() {
        if (sqlSessionFactory != null) {
            return;
        }
        Environment environment = new Environment("test", new JdbcTransactionFactory(), DataSourceFactory.getDataSource());
        MybatisConfiguration configuration = new MybatisConfiguration(environment);
        //configuration.setLogImpl(StdOutImpl.class);
        configuration.addMapper(PlusSysUserMapper.class);

        MybatisPlusInterceptor mybatisPlusInterceptor = new MybatisPlusInterceptor();
        mybatisPlusInterceptor.addInnerInterceptor(new PaginationInnerInterceptor());
        configuration.addInterceptor(mybatisPlusInterceptor);
        sqlSessionFactory = new SqlSessionFactoryBuilder()
                .build(configuration);
    }

    public static SqlSession getSqlSession() {
        return sqlSessionFactory.openSession();
    }
}
