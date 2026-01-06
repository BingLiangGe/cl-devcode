package cn.it.mybatis.po;

import java.util.Date;

public class VersionManagement {
    private Byte versionid;

    private Byte tenantid;

    private String productname;

    private String versionno;

    private String versioncontent;

    private String publiser;

    private Date publistime;

    private String attachname;

    private String attachurl;

    private String uploder;

    private Date uploadtime;

    private String remark;

    public Byte getVersionid() {
        return versionid;
    }

    public void setVersionid(Byte versionid) {
        this.versionid = versionid;
    }

    public Byte getTenantid() {
        return tenantid;
    }

    public void setTenantid(Byte tenantid) {
        this.tenantid = tenantid;
    }

    public String getProductname() {
        return productname;
    }

    public void setProductname(String productname) {
        this.productname = productname == null ? null : productname.trim();
    }

    public String getVersionno() {
        return versionno;
    }

    public void setVersionno(String versionno) {
        this.versionno = versionno == null ? null : versionno.trim();
    }

    public String getVersioncontent() {
        return versioncontent;
    }

    public void setVersioncontent(String versioncontent) {
        this.versioncontent = versioncontent == null ? null : versioncontent.trim();
    }

    public String getPubliser() {
        return publiser;
    }

    public void setPubliser(String publiser) {
        this.publiser = publiser == null ? null : publiser.trim();
    }

    public Date getPublistime() {
        return publistime;
    }

    public void setPublistime(Date publistime) {
        this.publistime = publistime;
    }

    public String getAttachname() {
        return attachname;
    }

    public void setAttachname(String attachname) {
        this.attachname = attachname == null ? null : attachname.trim();
    }

    public String getAttachurl() {
        return attachurl;
    }

    public void setAttachurl(String attachurl) {
        this.attachurl = attachurl == null ? null : attachurl.trim();
    }

    public String getUploder() {
        return uploder;
    }

    public void setUploder(String uploder) {
        this.uploder = uploder == null ? null : uploder.trim();
    }

    public Date getUploadtime() {
        return uploadtime;
    }

    public void setUploadtime(Date uploadtime) {
        this.uploadtime = uploadtime;
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark == null ? null : remark.trim();
    }
}