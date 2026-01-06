package com.chenlai.cloud.ems.util.enums;

/**
 * 单据类型枚举类：（1:表示揽件数据 2:表示扫描数据 3:表示签收数据）
 * 
 * @auther infi.wang
 */
public enum BillType implements EnumBase {

	/** 揽收件 */
	COLLECT(1),

	/** 扫描件 */
	TRANSIT(2),

	/** 签收件 */
	SIGN(3);

	/** 主键编码。 */
	private int id;

	/**
	 * 构造方法。
	 * 
	 * @param id 主键编码。
	 */
	private BillType(int id) {
		this.id = id;
	}

	/**
	 * 获取枚举的索引值。
	 * 
	 * @return 显示索引值
	 */
	public int getValue() {
		return this.id;
	}

	/**
	 * 获取枚举的显示文本。
	 * 
	 * @return 显示文本。
	 */
	public String getText() {
		return this.toString();
	}

	/**
	 * 
	 * 根据int值获取单据类型的枚举类型
	 *
	 * @param bint 枚举值
	 * @return 枚举对象
	 */
	public static BillType getBillType(int bint) {
		for (BillType btype : BillType.values()) {
			if (btype.getValue() == bint) {
				return btype;
			}
		}
		return null;
	}
}
