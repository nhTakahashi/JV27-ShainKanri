package com.nhs99999.ShainKanri.entity;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

/**
 * 社員情報を表すエンティティクラス
 */
@Entity
@Table(name = "shain")
public class Shain {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer shainId; // 社員ID

	@Column(name = "shain_mei")
	private String shainMei; // 社員名
	
	@Column(name = "mail_address", unique = true)
	private String mailAddress; // メールアドレス
	
	@Column(name = "password")
	private String password; // パスワード
	
	@ManyToOne
	@JoinColumn(name = "busho_id")
	private Busho busho; // 部署情報を保持するフィールド
	
	public Busho getBusho() {
		return busho;
	}

	public void setBusho(Busho busho) {
		this.busho = busho;
	}

	@Column(name = "yakushoku", nullable = true)
	private String yakushoku; // 役職 nullable = trueに設定することで、役職が未設定の場合でもエラーにならないようにする
	
	@Column(name = "nyusha_bi")
	private LocalDate nyushaBi; // 入社日
	
	@Column(name = "kyuuyo")
	private Integer kyuuyo; // 給与

	public Integer getShainId() {
		return shainId;
	}

	public void setShainId(Integer shainId) {
		this.shainId = shainId;
	}

	public String getShainMei() {
		return shainMei;
	}

	public void setShainMei(String shainMei) {
		this.shainMei = shainMei;
	}

	public String getMailAddress() {
		return mailAddress;
	}

	public void setMailAddress(String mailAddress) {
		this.mailAddress = mailAddress;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getYakushoku() {
		return yakushoku;
	}

	public void setYakushoku(String yakushoku) {
		this.yakushoku = yakushoku;
	}

	public LocalDate getNyushaBi() {
		return nyushaBi;
	}

	public void setNyushaBi(LocalDate nyushaBi) {
		this.nyushaBi = nyushaBi;
	}

	public Integer getKyuuyo() {
		return kyuuyo;
	}

	public void setKyuuyo(Integer kyuuyo) {
		this.kyuuyo = kyuuyo;
	}
}
