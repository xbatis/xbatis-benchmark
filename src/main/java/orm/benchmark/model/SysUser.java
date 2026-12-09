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


import cn.xbatis.db.annotations.Ignore;
import com.baomidou.mybatisplus.annotation.TableField;
import com.mybatisflex.annotation.Column;

import java.time.LocalTime;
import java.util.Date;
import java.util.Objects;


@com.mybatisflex.annotation.Table("sys_user")
@cn.xbatis.db.annotations.Table("sys_user")
@com.baomidou.mybatisplus.annotation.TableName(value = "sys_user")
public class SysUser {

    @Ignore
    @TableField(exist = false)
    @Column(ignore = true)
    private final Long sss = 0L;
    @cn.xbatis.db.annotations.TableId
    @com.baomidou.mybatisplus.annotation.TableId(type = com.baomidou.mybatisplus.annotation.IdType.AUTO)
    @com.mybatisflex.annotation.Id(keyType = com.mybatisflex.annotation.KeyType.Auto)
    public Integer id;
    private String username;
    private String password;
    private String nickname;
    private String email;
    private Date createTime;
    private String code1;
    private String code2;
    private String code3;
    private String code4;
    private String code5;
    private String code6;
    private String code7;
    private String code8;
    private String code9;
    private String code10;
    private String code11;
    private String code12;
    private String code13;
    @TableField("username")
    @cn.xbatis.db.annotations.TableField("username")
    @Column("username")
    private String xx;

    @TableField(exist = false)
    @Column(ignore = true)
    @cn.xbatis.db.annotations.TableField(exists = false)
    private final transient LocalTime now = LocalTime.now();

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getNickname() {
        return nickname;
    }

    public void setNickname(String nickname) {
        this.nickname = nickname;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Date getCreateTime() {
        return createTime;
    }

    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }

    public String getCode1() {
        return code1;
    }

    public void setCode1(String code1) {
        this.code1 = code1;
    }

    public String getCode2() {
        return code2;
    }

    public void setCode2(String code2) {
        this.code2 = code2;
    }

    public String getCode3() {
        return code3;
    }

    public void setCode3(String code3) {
        this.code3 = code3;
    }

    public String getCode4() {
        return code4;
    }

    public void setCode4(String code4) {
        this.code4 = code4;
    }

    public String getCode5() {
        return code5;
    }

    public void setCode5(String code5) {
        this.code5 = code5;
    }

    public String getCode6() {
        return code6;
    }

    public void setCode6(String code6) {
        this.code6 = code6;
    }

    public String getCode7() {
        return code7;
    }

    public void setCode7(String code7) {
        this.code7 = code7;
    }

    public String getCode8() {
        return code8;
    }

    public void setCode8(String code8) {
        this.code8 = code8;
    }

    public String getCode9() {
        return code9;
    }

    public void setCode9(String code9) {
        this.code9 = code9;
    }

    public String getCode10() {
        return code10;
    }

    public void setCode10(String code10) {
        this.code10 = code10;
    }

    public String getCode11() {
        return code11;
    }

    public void setCode11(String code11) {
        this.code11 = code11;
    }

    public String getCode12() {
        return code12;
    }

    public void setCode12(String code12) {
        this.code12 = code12;
    }

    public String getCode13() {
        return code13;
    }

    public void setCode13(String code13) {
        this.code13 = code13;
    }

    public String getCode13(int a) {
        return code13;
    }

    public String getXx() {
        return xx;
    }

    public void setXx(String xx) {
        this.xx = xx;
    }

    @Override
    public String toString() {
        return "SysUser{" +
                "id=" + id +
                ", username='" + username + '\'' +
                ", password='" + password + '\'' +
                ", nickname='" + nickname + '\'' +
                ", email='" + email + '\'' +
                ", createTime=" + createTime +
                ", code1='" + code1 + '\'' +
                ", code2='" + code2 + '\'' +
                ", code3='" + code3 + '\'' +
                ", code4='" + code4 + '\'' +
                ", code5='" + code5 + '\'' +
                ", code6='" + code6 + '\'' +
                ", code7='" + code7 + '\'' +
                ", code8='" + code8 + '\'' +
                ", code9='" + code9 + '\'' +
                ", code10='" + code10 + '\'' +
                ", code11='" + code11 + '\'' +
                ", code12='" + code12 + '\'' +
                ", code13='" + code13 + '\'' +
                ", sss='" + sss + '\'' +
                ", xx='" + xx + '\'' +
                ", now='" + now + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        SysUser sysUser = (SysUser) o;
        return Objects.equals(sss, sysUser.sss) && Objects.equals(id, sysUser.id) && Objects.equals(username, sysUser.username) && Objects.equals(password, sysUser.password) && Objects.equals(nickname, sysUser.nickname) && Objects.equals(email, sysUser.email) && Objects.equals(createTime, sysUser.createTime) && Objects.equals(code1, sysUser.code1) && Objects.equals(code2, sysUser.code2) && Objects.equals(code3, sysUser.code3) && Objects.equals(code4, sysUser.code4) && Objects.equals(code5, sysUser.code5) && Objects.equals(code6, sysUser.code6) && Objects.equals(code7, sysUser.code7) && Objects.equals(code8, sysUser.code8) && Objects.equals(code9, sysUser.code9) && Objects.equals(code10, sysUser.code10) && Objects.equals(code11, sysUser.code11) && Objects.equals(code12, sysUser.code12) && Objects.equals(code13, sysUser.code13);
    }

    @Override
    public int hashCode() {
        return Objects.hash(sss, id, username, password, nickname, email, createTime, code1, code2, code3, code4, code5, code6, code7, code8, code9, code10, code11, code12, code13);
    }
}
