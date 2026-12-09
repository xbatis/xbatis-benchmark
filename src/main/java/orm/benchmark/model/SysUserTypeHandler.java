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

package orm.benchmark.model;

import org.apache.ibatis.type.BaseTypeHandler;
import org.apache.ibatis.type.JdbcType;

import java.sql.CallableStatement;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class SysUserTypeHandler extends BaseTypeHandler<SysUser2> {
    private SysUser2 sysUser2 = new SysUser2();

    @Override
    public void setNonNullParameter(PreparedStatement ps, int i, SysUser2 parameter, JdbcType jdbcType) throws SQLException {

    }

    private SysUser2 parse(ResultSet rs) throws SQLException {


        sysUser2.setId(rs.getInt("id"));

        sysUser2.setUsername(rs.getString("username"));

        sysUser2.setPassword(rs.getString("password"));


        sysUser2.setNickname(rs.getString("nickname"));


        sysUser2.setEmail(rs.getString("email"));


        sysUser2.setCreateTime(rs.getTimestamp("create_time"));


        sysUser2.setCode1(rs.getString("code1"));


        sysUser2.setCode2(rs.getString("code2"));


        sysUser2.setCode3(rs.getString("code3"));


        sysUser2.setCode4(rs.getString("code4"));


        sysUser2.setCode5(rs.getString("code5"));


        sysUser2.setCode6(rs.getString("code6"));


        sysUser2.setCode7(rs.getString("code7"));


        sysUser2.setCode8(rs.getString("code8"));


        sysUser2.setCode9(rs.getString("code9"));


        sysUser2.setCode10(rs.getString("code10"));


        sysUser2.setCode11(rs.getString("code11"));


        sysUser2.setCode12(rs.getString("code12"));


        sysUser2.setCode13(rs.getString("code13"));


        return sysUser2;
    }

    @Override
    public SysUser2 getNullableResult(ResultSet rs, String columnName) throws SQLException {
        return parse(rs);
    }

    @Override
    public SysUser2 getNullableResult(ResultSet rs, int columnIndex) throws SQLException {
        return parse(rs);
    }

    @Override
    public SysUser2 getNullableResult(CallableStatement cs, int columnIndex) throws SQLException {
        return null;
    }
}
