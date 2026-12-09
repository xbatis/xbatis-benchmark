package orm.benchmark.vo;


import cn.xbatis.db.annotations.ResultEntityField;
import orm.benchmark.model.SysUser;


//@ResultEntity(SysUser.class)
public class SysUserVo extends SysUser {

    @ResultEntityField(property = "username", target = SysUser.class, storey = 2)
    private String username2;

    public String getUsername2() {
        return username2;
    }

    public void setUsername2(String username2) {
        this.username2 = username2;
    }

    @Override
    public String toString() {
        return "SysUserVo{" +
                "username2='" + username2 + '\'' +
                ", parent=" + super.toString() +
                '}';
    }
}
