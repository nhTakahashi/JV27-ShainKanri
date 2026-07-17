package com.nhs99999.ShainKanri.shain;

import java.time.LocalDate;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

/**
 * 社員情報のフォームクラス
 */
public class ShainForm {
	@NotBlank(message = "社員名は必須です")
	private String shainMei; // 社員名
	@NotBlank(message = "メールアドレスは必須です")
	private String mailAddress; // メールアドレス
	@NotBlank(message = "パスワードは必須です")
	private String password; // パスワード
	private Integer bushoId; // 部署ID
	private String yakushoku; // 役職
	@NotNull(message = "入社日は必須です")
	private LocalDate nyushaBi; // 入社日
	private Integer kyuuyo; // 給与
	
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
	public Integer getBushoId() {
		return bushoId;
	}
	public void setBushoId(Integer bushoId) {
		this.bushoId = bushoId;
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
		// 入社日を文字列からLocalDateに変換して設定する
		//this.nyushaBi = LocalDate.parse(nyushaBi);
	}
	public Integer getKyuuyo() {
		return kyuuyo;
	}
	public void setKyuuyo(Integer kyuuyo) {
		this.kyuuyo = kyuuyo;
	}

}
