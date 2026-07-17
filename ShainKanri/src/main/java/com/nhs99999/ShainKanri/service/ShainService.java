package com.nhs99999.ShainKanri.service;

import jakarta.transaction.Transactional;

import org.springframework.stereotype.Service;

import com.nhs99999.ShainKanri.entity.Busho;
import com.nhs99999.ShainKanri.entity.Shain;
import com.nhs99999.ShainKanri.repository.ShainRepository;
import com.nhs99999.ShainKanri.shain.ShainForm;

/**
 * 社員情報のサービスクラス
 */
@Service
public class ShainService {
	private final ShainRepository shainRepository;
	/**
	 * コンストラクタでShainRepositoryを注入する
	 * @param shainRepository 社員情報のリポジトリ
	 */
	public ShainService(ShainRepository shainRepository) {
		this.shainRepository = shainRepository;
	}

	/**
	 * 社員情報を登録する
	 * @param shain 登録する社員情報
	 */
	@Transactional
	public void save(ShainForm form) {
		// ShainFormからShainエンティティに変換して保存する処理を実装する
		// 例: shainRepository.save(shain);
		Shain shain = new Shain();
		shain.setShainMei(form.getShainMei());
		shain.setMailAddress(form.getMailAddress());
		shain.setPassword(form.getPassword());
//		shain.setBushoId(form.getBushoId());
		// BushoIdをBushoオブジェクトに変換して設定する
		shain.setBusho(form.getBushoId() != null ? new Busho(form.getBushoId()) : null);
		shain.setYakushoku(form.getYakushoku());
		shain.setNyushaBi(form.getNyushaBi());
		shain.setKyuuyo(form.getKyuuyo());
		shainRepository.save(shain);
	}
	
	/**
	 * 社員情報を更新する
	 * @param shain 更新する社員情報
	 */
	@Transactional
	public void update(Integer shainId, ShainForm form) {
		Shain shain = new Shain();
		shain.setShainId(shainId);
		shain.setShainMei(form.getShainMei());
		shain.setMailAddress(form.getMailAddress());
		shain.setPassword(form.getPassword());
		shain.setBusho(form.getBushoId() != null ? new Busho(form
				.getBushoId()) : null);
		shain.setYakushoku(form.getYakushoku());
		shain.setNyushaBi(form.getNyushaBi());
		shain.setKyuuyo(form.getKyuuyo());
		
		shainRepository.save(shain);
	}
}
