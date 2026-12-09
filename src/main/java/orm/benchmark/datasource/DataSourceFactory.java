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

package orm.benchmark.datasource;


import org.springframework.jdbc.datasource.embedded.EmbeddedDatabaseBuilder;
import org.springframework.jdbc.datasource.embedded.EmbeddedDatabaseType;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class DataSourceFactory {

    private static int i = 0;

    public static DataSource getDataSource() {
        DataSource dataSource = new EmbeddedDatabaseBuilder()
                .setName("db" + (i++))
                .setType(EmbeddedDatabaseType.H2)
                .addScript("schema.sql")
                .build();
        initData(dataSource);
        return dataSource;
    }

    public static void initData(DataSource dataSource) {
        for (int i = 1; i <= 20000; i++) {
            try (Connection connection = dataSource.getConnection()) {
                String userName = "admin" + i;
                String sql = "INSERT INTO sys_user (" +
                        "username, password,  nickname, email, create_time)" +
                        " VALUES " +
                        "( ?,?,?,?,?)";
                PreparedStatement statement = connection.prepareStatement(sql);
                int index = 1;
                statement.setString(index++, userName);
                statement.setString(index++, "password" + i);
                statement.setString(index++, "hello" + i);
                statement.setString(index++, "abc-127@live.cn");
                statement.setDate(index++, new Date(System.currentTimeMillis()));

                statement.execute();
                statement.close();
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
