package com.nhs99999.ShainKanri.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/**
 * 部署情報を表すエンティティクラス
 */
@Entity
@Table(name = "busho")
public class Busho {
	/**
	 * デフォルトコンストラクタ（JPAエンティティに必須）
	 */
	public Busho() {
	}

	/**
	 * コンストラクタ
	 */
	public Busho(Integer bushoId) {
		this.bushoId = bushoId;
	}
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer bushoId; // 部署ID
	
	@Column(name = "busho_mei")
	private String bushoMei; // 部署名

	public Integer getBushoId() {
		return bushoId;
	}

	public void setBushoId(Integer bushoId) {
		this.bushoId = bushoId;
	}

	public String getBushoMei() {
		return bushoMei;
	}

	public void setBushoMei(String bushoMei) {
		this.bushoMei = bushoMei;
	}

}
