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

package orm.benchmark.plus.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import orm.benchmark.model.SysUser;
import orm.benchmark.vo.SysUserVo;

import java.util.List;

public interface PlusSysUserMapper extends BaseMapper<SysUser> {

    @Select("select ${qw},t2.username as username2 from sys_user t join sys_user t2 on t.id=t2.id limit #{limit}")
    List<SysUserVo> join(@Param("qw") String qw, @Param("limit") int limit);
}
