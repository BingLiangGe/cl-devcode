package cn.it.mybatis.po;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class VersionManagementExample {
    protected String orderByClause;

    protected boolean distinct;

    protected List<Criteria> oredCriteria;

    public VersionManagementExample() {
        oredCriteria = new ArrayList<Criteria>();
    }

    public void setOrderByClause(String orderByClause) {
        this.orderByClause = orderByClause;
    }

    public String getOrderByClause() {
        return orderByClause;
    }

    public void setDistinct(boolean distinct) {
        this.distinct = distinct;
    }

    public boolean isDistinct() {
        return distinct;
    }

    public List<Criteria> getOredCriteria() {
        return oredCriteria;
    }

    public void or(Criteria criteria) {
        oredCriteria.add(criteria);
    }

    public Criteria or() {
        Criteria criteria = createCriteriaInternal();
        oredCriteria.add(criteria);
        return criteria;
    }

    public Criteria createCriteria() {
        Criteria criteria = createCriteriaInternal();
        if (oredCriteria.size() == 0) {
            oredCriteria.add(criteria);
        }
        return criteria;
    }

    protected Criteria createCriteriaInternal() {
        Criteria criteria = new Criteria();
        return criteria;
    }

    public void clear() {
        oredCriteria.clear();
        orderByClause = null;
        distinct = false;
    }

    protected abstract static class GeneratedCriteria {
        protected List<Criterion> criteria;

        protected GeneratedCriteria() {
            super();
            criteria = new ArrayList<Criterion>();
        }

        public boolean isValid() {
            return criteria.size() > 0;
        }

        public List<Criterion> getAllCriteria() {
            return criteria;
        }

        public List<Criterion> getCriteria() {
            return criteria;
        }

        protected void addCriterion(String condition) {
            if (condition == null) {
                throw new RuntimeException("Value for condition cannot be null");
            }
            criteria.add(new Criterion(condition));
        }

        protected void addCriterion(String condition, Object value, String property) {
            if (value == null) {
                throw new RuntimeException("Value for " + property + " cannot be null");
            }
            criteria.add(new Criterion(condition, value));
        }

        protected void addCriterion(String condition, Object value1, Object value2, String property) {
            if (value1 == null || value2 == null) {
                throw new RuntimeException("Between values for " + property + " cannot be null");
            }
            criteria.add(new Criterion(condition, value1, value2));
        }

        public Criteria andVersionidIsNull() {
            addCriterion("versionid is null");
            return (Criteria) this;
        }

        public Criteria andVersionidIsNotNull() {
            addCriterion("versionid is not null");
            return (Criteria) this;
        }

        public Criteria andVersionidEqualTo(Byte value) {
            addCriterion("versionid =", value, "versionid");
            return (Criteria) this;
        }

        public Criteria andVersionidNotEqualTo(Byte value) {
            addCriterion("versionid <>", value, "versionid");
            return (Criteria) this;
        }

        public Criteria andVersionidGreaterThan(Byte value) {
            addCriterion("versionid >", value, "versionid");
            return (Criteria) this;
        }

        public Criteria andVersionidGreaterThanOrEqualTo(Byte value) {
            addCriterion("versionid >=", value, "versionid");
            return (Criteria) this;
        }

        public Criteria andVersionidLessThan(Byte value) {
            addCriterion("versionid <", value, "versionid");
            return (Criteria) this;
        }

        public Criteria andVersionidLessThanOrEqualTo(Byte value) {
            addCriterion("versionid <=", value, "versionid");
            return (Criteria) this;
        }

        public Criteria andVersionidIn(List<Byte> values) {
            addCriterion("versionid in", values, "versionid");
            return (Criteria) this;
        }

        public Criteria andVersionidNotIn(List<Byte> values) {
            addCriterion("versionid not in", values, "versionid");
            return (Criteria) this;
        }

        public Criteria andVersionidBetween(Byte value1, Byte value2) {
            addCriterion("versionid between", value1, value2, "versionid");
            return (Criteria) this;
        }

        public Criteria andVersionidNotBetween(Byte value1, Byte value2) {
            addCriterion("versionid not between", value1, value2, "versionid");
            return (Criteria) this;
        }

        public Criteria andTenantidIsNull() {
            addCriterion("tenantid is null");
            return (Criteria) this;
        }

        public Criteria andTenantidIsNotNull() {
            addCriterion("tenantid is not null");
            return (Criteria) this;
        }

        public Criteria andTenantidEqualTo(Byte value) {
            addCriterion("tenantid =", value, "tenantid");
            return (Criteria) this;
        }

        public Criteria andTenantidNotEqualTo(Byte value) {
            addCriterion("tenantid <>", value, "tenantid");
            return (Criteria) this;
        }

        public Criteria andTenantidGreaterThan(Byte value) {
            addCriterion("tenantid >", value, "tenantid");
            return (Criteria) this;
        }

        public Criteria andTenantidGreaterThanOrEqualTo(Byte value) {
            addCriterion("tenantid >=", value, "tenantid");
            return (Criteria) this;
        }

        public Criteria andTenantidLessThan(Byte value) {
            addCriterion("tenantid <", value, "tenantid");
            return (Criteria) this;
        }

        public Criteria andTenantidLessThanOrEqualTo(Byte value) {
            addCriterion("tenantid <=", value, "tenantid");
            return (Criteria) this;
        }

        public Criteria andTenantidIn(List<Byte> values) {
            addCriterion("tenantid in", values, "tenantid");
            return (Criteria) this;
        }

        public Criteria andTenantidNotIn(List<Byte> values) {
            addCriterion("tenantid not in", values, "tenantid");
            return (Criteria) this;
        }

        public Criteria andTenantidBetween(Byte value1, Byte value2) {
            addCriterion("tenantid between", value1, value2, "tenantid");
            return (Criteria) this;
        }

        public Criteria andTenantidNotBetween(Byte value1, Byte value2) {
            addCriterion("tenantid not between", value1, value2, "tenantid");
            return (Criteria) this;
        }

        public Criteria andProductnameIsNull() {
            addCriterion("productname is null");
            return (Criteria) this;
        }

        public Criteria andProductnameIsNotNull() {
            addCriterion("productname is not null");
            return (Criteria) this;
        }

        public Criteria andProductnameEqualTo(String value) {
            addCriterion("productname =", value, "productname");
            return (Criteria) this;
        }

        public Criteria andProductnameNotEqualTo(String value) {
            addCriterion("productname <>", value, "productname");
            return (Criteria) this;
        }

        public Criteria andProductnameGreaterThan(String value) {
            addCriterion("productname >", value, "productname");
            return (Criteria) this;
        }

        public Criteria andProductnameGreaterThanOrEqualTo(String value) {
            addCriterion("productname >=", value, "productname");
            return (Criteria) this;
        }

        public Criteria andProductnameLessThan(String value) {
            addCriterion("productname <", value, "productname");
            return (Criteria) this;
        }

        public Criteria andProductnameLessThanOrEqualTo(String value) {
            addCriterion("productname <=", value, "productname");
            return (Criteria) this;
        }

        public Criteria andProductnameLike(String value) {
            addCriterion("productname like", value, "productname");
            return (Criteria) this;
        }

        public Criteria andProductnameNotLike(String value) {
            addCriterion("productname not like", value, "productname");
            return (Criteria) this;
        }

        public Criteria andProductnameIn(List<String> values) {
            addCriterion("productname in", values, "productname");
            return (Criteria) this;
        }

        public Criteria andProductnameNotIn(List<String> values) {
            addCriterion("productname not in", values, "productname");
            return (Criteria) this;
        }

        public Criteria andProductnameBetween(String value1, String value2) {
            addCriterion("productname between", value1, value2, "productname");
            return (Criteria) this;
        }

        public Criteria andProductnameNotBetween(String value1, String value2) {
            addCriterion("productname not between", value1, value2, "productname");
            return (Criteria) this;
        }

        public Criteria andVersionnoIsNull() {
            addCriterion("versionno is null");
            return (Criteria) this;
        }

        public Criteria andVersionnoIsNotNull() {
            addCriterion("versionno is not null");
            return (Criteria) this;
        }

        public Criteria andVersionnoEqualTo(String value) {
            addCriterion("versionno =", value, "versionno");
            return (Criteria) this;
        }

        public Criteria andVersionnoNotEqualTo(String value) {
            addCriterion("versionno <>", value, "versionno");
            return (Criteria) this;
        }

        public Criteria andVersionnoGreaterThan(String value) {
            addCriterion("versionno >", value, "versionno");
            return (Criteria) this;
        }

        public Criteria andVersionnoGreaterThanOrEqualTo(String value) {
            addCriterion("versionno >=", value, "versionno");
            return (Criteria) this;
        }

        public Criteria andVersionnoLessThan(String value) {
            addCriterion("versionno <", value, "versionno");
            return (Criteria) this;
        }

        public Criteria andVersionnoLessThanOrEqualTo(String value) {
            addCriterion("versionno <=", value, "versionno");
            return (Criteria) this;
        }

        public Criteria andVersionnoLike(String value) {
            addCriterion("versionno like", value, "versionno");
            return (Criteria) this;
        }

        public Criteria andVersionnoNotLike(String value) {
            addCriterion("versionno not like", value, "versionno");
            return (Criteria) this;
        }

        public Criteria andVersionnoIn(List<String> values) {
            addCriterion("versionno in", values, "versionno");
            return (Criteria) this;
        }

        public Criteria andVersionnoNotIn(List<String> values) {
            addCriterion("versionno not in", values, "versionno");
            return (Criteria) this;
        }

        public Criteria andVersionnoBetween(String value1, String value2) {
            addCriterion("versionno between", value1, value2, "versionno");
            return (Criteria) this;
        }

        public Criteria andVersionnoNotBetween(String value1, String value2) {
            addCriterion("versionno not between", value1, value2, "versionno");
            return (Criteria) this;
        }

        public Criteria andVersioncontentIsNull() {
            addCriterion("versioncontent is null");
            return (Criteria) this;
        }

        public Criteria andVersioncontentIsNotNull() {
            addCriterion("versioncontent is not null");
            return (Criteria) this;
        }

        public Criteria andVersioncontentEqualTo(String value) {
            addCriterion("versioncontent =", value, "versioncontent");
            return (Criteria) this;
        }

        public Criteria andVersioncontentNotEqualTo(String value) {
            addCriterion("versioncontent <>", value, "versioncontent");
            return (Criteria) this;
        }

        public Criteria andVersioncontentGreaterThan(String value) {
            addCriterion("versioncontent >", value, "versioncontent");
            return (Criteria) this;
        }

        public Criteria andVersioncontentGreaterThanOrEqualTo(String value) {
            addCriterion("versioncontent >=", value, "versioncontent");
            return (Criteria) this;
        }

        public Criteria andVersioncontentLessThan(String value) {
            addCriterion("versioncontent <", value, "versioncontent");
            return (Criteria) this;
        }

        public Criteria andVersioncontentLessThanOrEqualTo(String value) {
            addCriterion("versioncontent <=", value, "versioncontent");
            return (Criteria) this;
        }

        public Criteria andVersioncontentLike(String value) {
            addCriterion("versioncontent like", value, "versioncontent");
            return (Criteria) this;
        }

        public Criteria andVersioncontentNotLike(String value) {
            addCriterion("versioncontent not like", value, "versioncontent");
            return (Criteria) this;
        }

        public Criteria andVersioncontentIn(List<String> values) {
            addCriterion("versioncontent in", values, "versioncontent");
            return (Criteria) this;
        }

        public Criteria andVersioncontentNotIn(List<String> values) {
            addCriterion("versioncontent not in", values, "versioncontent");
            return (Criteria) this;
        }

        public Criteria andVersioncontentBetween(String value1, String value2) {
            addCriterion("versioncontent between", value1, value2, "versioncontent");
            return (Criteria) this;
        }

        public Criteria andVersioncontentNotBetween(String value1, String value2) {
            addCriterion("versioncontent not between", value1, value2, "versioncontent");
            return (Criteria) this;
        }

        public Criteria andPubliserIsNull() {
            addCriterion("publiser is null");
            return (Criteria) this;
        }

        public Criteria andPubliserIsNotNull() {
            addCriterion("publiser is not null");
            return (Criteria) this;
        }

        public Criteria andPubliserEqualTo(String value) {
            addCriterion("publiser =", value, "publiser");
            return (Criteria) this;
        }

        public Criteria andPubliserNotEqualTo(String value) {
            addCriterion("publiser <>", value, "publiser");
            return (Criteria) this;
        }

        public Criteria andPubliserGreaterThan(String value) {
            addCriterion("publiser >", value, "publiser");
            return (Criteria) this;
        }

        public Criteria andPubliserGreaterThanOrEqualTo(String value) {
            addCriterion("publiser >=", value, "publiser");
            return (Criteria) this;
        }

        public Criteria andPubliserLessThan(String value) {
            addCriterion("publiser <", value, "publiser");
            return (Criteria) this;
        }

        public Criteria andPubliserLessThanOrEqualTo(String value) {
            addCriterion("publiser <=", value, "publiser");
            return (Criteria) this;
        }

        public Criteria andPubliserLike(String value) {
            addCriterion("publiser like", value, "publiser");
            return (Criteria) this;
        }

        public Criteria andPubliserNotLike(String value) {
            addCriterion("publiser not like", value, "publiser");
            return (Criteria) this;
        }

        public Criteria andPubliserIn(List<String> values) {
            addCriterion("publiser in", values, "publiser");
            return (Criteria) this;
        }

        public Criteria andPubliserNotIn(List<String> values) {
            addCriterion("publiser not in", values, "publiser");
            return (Criteria) this;
        }

        public Criteria andPubliserBetween(String value1, String value2) {
            addCriterion("publiser between", value1, value2, "publiser");
            return (Criteria) this;
        }

        public Criteria andPubliserNotBetween(String value1, String value2) {
            addCriterion("publiser not between", value1, value2, "publiser");
            return (Criteria) this;
        }

        public Criteria andPublistimeIsNull() {
            addCriterion("publistime is null");
            return (Criteria) this;
        }

        public Criteria andPublistimeIsNotNull() {
            addCriterion("publistime is not null");
            return (Criteria) this;
        }

        public Criteria andPublistimeEqualTo(Date value) {
            addCriterion("publistime =", value, "publistime");
            return (Criteria) this;
        }

        public Criteria andPublistimeNotEqualTo(Date value) {
            addCriterion("publistime <>", value, "publistime");
            return (Criteria) this;
        }

        public Criteria andPublistimeGreaterThan(Date value) {
            addCriterion("publistime >", value, "publistime");
            return (Criteria) this;
        }

        public Criteria andPublistimeGreaterThanOrEqualTo(Date value) {
            addCriterion("publistime >=", value, "publistime");
            return (Criteria) this;
        }

        public Criteria andPublistimeLessThan(Date value) {
            addCriterion("publistime <", value, "publistime");
            return (Criteria) this;
        }

        public Criteria andPublistimeLessThanOrEqualTo(Date value) {
            addCriterion("publistime <=", value, "publistime");
            return (Criteria) this;
        }

        public Criteria andPublistimeIn(List<Date> values) {
            addCriterion("publistime in", values, "publistime");
            return (Criteria) this;
        }

        public Criteria andPublistimeNotIn(List<Date> values) {
            addCriterion("publistime not in", values, "publistime");
            return (Criteria) this;
        }

        public Criteria andPublistimeBetween(Date value1, Date value2) {
            addCriterion("publistime between", value1, value2, "publistime");
            return (Criteria) this;
        }

        public Criteria andPublistimeNotBetween(Date value1, Date value2) {
            addCriterion("publistime not between", value1, value2, "publistime");
            return (Criteria) this;
        }

        public Criteria andAttachnameIsNull() {
            addCriterion("attachname is null");
            return (Criteria) this;
        }

        public Criteria andAttachnameIsNotNull() {
            addCriterion("attachname is not null");
            return (Criteria) this;
        }

        public Criteria andAttachnameEqualTo(String value) {
            addCriterion("attachname =", value, "attachname");
            return (Criteria) this;
        }

        public Criteria andAttachnameNotEqualTo(String value) {
            addCriterion("attachname <>", value, "attachname");
            return (Criteria) this;
        }

        public Criteria andAttachnameGreaterThan(String value) {
            addCriterion("attachname >", value, "attachname");
            return (Criteria) this;
        }

        public Criteria andAttachnameGreaterThanOrEqualTo(String value) {
            addCriterion("attachname >=", value, "attachname");
            return (Criteria) this;
        }

        public Criteria andAttachnameLessThan(String value) {
            addCriterion("attachname <", value, "attachname");
            return (Criteria) this;
        }

        public Criteria andAttachnameLessThanOrEqualTo(String value) {
            addCriterion("attachname <=", value, "attachname");
            return (Criteria) this;
        }

        public Criteria andAttachnameLike(String value) {
            addCriterion("attachname like", value, "attachname");
            return (Criteria) this;
        }

        public Criteria andAttachnameNotLike(String value) {
            addCriterion("attachname not like", value, "attachname");
            return (Criteria) this;
        }

        public Criteria andAttachnameIn(List<String> values) {
            addCriterion("attachname in", values, "attachname");
            return (Criteria) this;
        }

        public Criteria andAttachnameNotIn(List<String> values) {
            addCriterion("attachname not in", values, "attachname");
            return (Criteria) this;
        }

        public Criteria andAttachnameBetween(String value1, String value2) {
            addCriterion("attachname between", value1, value2, "attachname");
            return (Criteria) this;
        }

        public Criteria andAttachnameNotBetween(String value1, String value2) {
            addCriterion("attachname not between", value1, value2, "attachname");
            return (Criteria) this;
        }

        public Criteria andAttachurlIsNull() {
            addCriterion("attachurl is null");
            return (Criteria) this;
        }

        public Criteria andAttachurlIsNotNull() {
            addCriterion("attachurl is not null");
            return (Criteria) this;
        }

        public Criteria andAttachurlEqualTo(String value) {
            addCriterion("attachurl =", value, "attachurl");
            return (Criteria) this;
        }

        public Criteria andAttachurlNotEqualTo(String value) {
            addCriterion("attachurl <>", value, "attachurl");
            return (Criteria) this;
        }

        public Criteria andAttachurlGreaterThan(String value) {
            addCriterion("attachurl >", value, "attachurl");
            return (Criteria) this;
        }

        public Criteria andAttachurlGreaterThanOrEqualTo(String value) {
            addCriterion("attachurl >=", value, "attachurl");
            return (Criteria) this;
        }

        public Criteria andAttachurlLessThan(String value) {
            addCriterion("attachurl <", value, "attachurl");
            return (Criteria) this;
        }

        public Criteria andAttachurlLessThanOrEqualTo(String value) {
            addCriterion("attachurl <=", value, "attachurl");
            return (Criteria) this;
        }

        public Criteria andAttachurlLike(String value) {
            addCriterion("attachurl like", value, "attachurl");
            return (Criteria) this;
        }

        public Criteria andAttachurlNotLike(String value) {
            addCriterion("attachurl not like", value, "attachurl");
            return (Criteria) this;
        }

        public Criteria andAttachurlIn(List<String> values) {
            addCriterion("attachurl in", values, "attachurl");
            return (Criteria) this;
        }

        public Criteria andAttachurlNotIn(List<String> values) {
            addCriterion("attachurl not in", values, "attachurl");
            return (Criteria) this;
        }

        public Criteria andAttachurlBetween(String value1, String value2) {
            addCriterion("attachurl between", value1, value2, "attachurl");
            return (Criteria) this;
        }

        public Criteria andAttachurlNotBetween(String value1, String value2) {
            addCriterion("attachurl not between", value1, value2, "attachurl");
            return (Criteria) this;
        }

        public Criteria andUploderIsNull() {
            addCriterion("uploder is null");
            return (Criteria) this;
        }

        public Criteria andUploderIsNotNull() {
            addCriterion("uploder is not null");
            return (Criteria) this;
        }

        public Criteria andUploderEqualTo(String value) {
            addCriterion("uploder =", value, "uploder");
            return (Criteria) this;
        }

        public Criteria andUploderNotEqualTo(String value) {
            addCriterion("uploder <>", value, "uploder");
            return (Criteria) this;
        }

        public Criteria andUploderGreaterThan(String value) {
            addCriterion("uploder >", value, "uploder");
            return (Criteria) this;
        }

        public Criteria andUploderGreaterThanOrEqualTo(String value) {
            addCriterion("uploder >=", value, "uploder");
            return (Criteria) this;
        }

        public Criteria andUploderLessThan(String value) {
            addCriterion("uploder <", value, "uploder");
            return (Criteria) this;
        }

        public Criteria andUploderLessThanOrEqualTo(String value) {
            addCriterion("uploder <=", value, "uploder");
            return (Criteria) this;
        }

        public Criteria andUploderLike(String value) {
            addCriterion("uploder like", value, "uploder");
            return (Criteria) this;
        }

        public Criteria andUploderNotLike(String value) {
            addCriterion("uploder not like", value, "uploder");
            return (Criteria) this;
        }

        public Criteria andUploderIn(List<String> values) {
            addCriterion("uploder in", values, "uploder");
            return (Criteria) this;
        }

        public Criteria andUploderNotIn(List<String> values) {
            addCriterion("uploder not in", values, "uploder");
            return (Criteria) this;
        }

        public Criteria andUploderBetween(String value1, String value2) {
            addCriterion("uploder between", value1, value2, "uploder");
            return (Criteria) this;
        }

        public Criteria andUploderNotBetween(String value1, String value2) {
            addCriterion("uploder not between", value1, value2, "uploder");
            return (Criteria) this;
        }

        public Criteria andUploadtimeIsNull() {
            addCriterion("uploadTime is null");
            return (Criteria) this;
        }

        public Criteria andUploadtimeIsNotNull() {
            addCriterion("uploadTime is not null");
            return (Criteria) this;
        }

        public Criteria andUploadtimeEqualTo(Date value) {
            addCriterion("uploadTime =", value, "uploadtime");
            return (Criteria) this;
        }

        public Criteria andUploadtimeNotEqualTo(Date value) {
            addCriterion("uploadTime <>", value, "uploadtime");
            return (Criteria) this;
        }

        public Criteria andUploadtimeGreaterThan(Date value) {
            addCriterion("uploadTime >", value, "uploadtime");
            return (Criteria) this;
        }

        public Criteria andUploadtimeGreaterThanOrEqualTo(Date value) {
            addCriterion("uploadTime >=", value, "uploadtime");
            return (Criteria) this;
        }

        public Criteria andUploadtimeLessThan(Date value) {
            addCriterion("uploadTime <", value, "uploadtime");
            return (Criteria) this;
        }

        public Criteria andUploadtimeLessThanOrEqualTo(Date value) {
            addCriterion("uploadTime <=", value, "uploadtime");
            return (Criteria) this;
        }

        public Criteria andUploadtimeIn(List<Date> values) {
            addCriterion("uploadTime in", values, "uploadtime");
            return (Criteria) this;
        }

        public Criteria andUploadtimeNotIn(List<Date> values) {
            addCriterion("uploadTime not in", values, "uploadtime");
            return (Criteria) this;
        }

        public Criteria andUploadtimeBetween(Date value1, Date value2) {
            addCriterion("uploadTime between", value1, value2, "uploadtime");
            return (Criteria) this;
        }

        public Criteria andUploadtimeNotBetween(Date value1, Date value2) {
            addCriterion("uploadTime not between", value1, value2, "uploadtime");
            return (Criteria) this;
        }

        public Criteria andRemarkIsNull() {
            addCriterion("remark is null");
            return (Criteria) this;
        }

        public Criteria andRemarkIsNotNull() {
            addCriterion("remark is not null");
            return (Criteria) this;
        }

        public Criteria andRemarkEqualTo(String value) {
            addCriterion("remark =", value, "remark");
            return (Criteria) this;
        }

        public Criteria andRemarkNotEqualTo(String value) {
            addCriterion("remark <>", value, "remark");
            return (Criteria) this;
        }

        public Criteria andRemarkGreaterThan(String value) {
            addCriterion("remark >", value, "remark");
            return (Criteria) this;
        }

        public Criteria andRemarkGreaterThanOrEqualTo(String value) {
            addCriterion("remark >=", value, "remark");
            return (Criteria) this;
        }

        public Criteria andRemarkLessThan(String value) {
            addCriterion("remark <", value, "remark");
            return (Criteria) this;
        }

        public Criteria andRemarkLessThanOrEqualTo(String value) {
            addCriterion("remark <=", value, "remark");
            return (Criteria) this;
        }

        public Criteria andRemarkLike(String value) {
            addCriterion("remark like", value, "remark");
            return (Criteria) this;
        }

        public Criteria andRemarkNotLike(String value) {
            addCriterion("remark not like", value, "remark");
            return (Criteria) this;
        }

        public Criteria andRemarkIn(List<String> values) {
            addCriterion("remark in", values, "remark");
            return (Criteria) this;
        }

        public Criteria andRemarkNotIn(List<String> values) {
            addCriterion("remark not in", values, "remark");
            return (Criteria) this;
        }

        public Criteria andRemarkBetween(String value1, String value2) {
            addCriterion("remark between", value1, value2, "remark");
            return (Criteria) this;
        }

        public Criteria andRemarkNotBetween(String value1, String value2) {
            addCriterion("remark not between", value1, value2, "remark");
            return (Criteria) this;
        }
    }

    public static class Criteria extends GeneratedCriteria {

        protected Criteria() {
            super();
        }
    }

    public static class Criterion {
        private String condition;

        private Object value;

        private Object secondValue;

        private boolean noValue;

        private boolean singleValue;

        private boolean betweenValue;

        private boolean listValue;

        private String typeHandler;

        public String getCondition() {
            return condition;
        }

        public Object getValue() {
            return value;
        }

        public Object getSecondValue() {
            return secondValue;
        }

        public boolean isNoValue() {
            return noValue;
        }

        public boolean isSingleValue() {
            return singleValue;
        }

        public boolean isBetweenValue() {
            return betweenValue;
        }

        public boolean isListValue() {
            return listValue;
        }

        public String getTypeHandler() {
            return typeHandler;
        }

        protected Criterion(String condition) {
            super();
            this.condition = condition;
            this.typeHandler = null;
            this.noValue = true;
        }

        protected Criterion(String condition, Object value, String typeHandler) {
            super();
            this.condition = condition;
            this.value = value;
            this.typeHandler = typeHandler;
            if (value instanceof List<?>) {
                this.listValue = true;
            } else {
                this.singleValue = true;
            }
        }

        protected Criterion(String condition, Object value) {
            this(condition, value, null);
        }

        protected Criterion(String condition, Object value, Object secondValue, String typeHandler) {
            super();
            this.condition = condition;
            this.value = value;
            this.secondValue = secondValue;
            this.typeHandler = typeHandler;
            this.betweenValue = true;
        }

        protected Criterion(String condition, Object value, Object secondValue) {
            this(condition, value, secondValue, null);
        }
    }
}