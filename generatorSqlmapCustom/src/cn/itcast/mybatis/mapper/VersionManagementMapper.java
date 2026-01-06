package cn.itcast.mybatis.mapper;

import cn.it.mybatis.po.VersionManagement;
import cn.it.mybatis.po.VersionManagementExample;
import java.util.List;
import org.apache.ibatis.annotations.Param;

public interface VersionManagementMapper {
    int countByExample(VersionManagementExample example);

    int deleteByExample(VersionManagementExample example);

    int deleteByPrimaryKey(Byte versionid);

    int insert(VersionManagement record);

    int insertSelective(VersionManagement record);

    List<VersionManagement> selectByExample(VersionManagementExample example);

    VersionManagement selectByPrimaryKey(Byte versionid);

    int updateByExampleSelective(@Param("record") VersionManagement record, @Param("example") VersionManagementExample example);

    int updateByExample(@Param("record") VersionManagement record, @Param("example") VersionManagementExample example);

    int updateByPrimaryKeySelective(VersionManagement record);

    int updateByPrimaryKey(VersionManagement record);
}