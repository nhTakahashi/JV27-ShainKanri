package com.nhs99999.ShainKanri.service;

import java.util.List;
import java.util.Optional;

import jakarta.transaction.Transactional;

import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import com.nhs99999.ShainKanri.entity.Busho;
import com.nhs99999.ShainKanri.entity.Shain;
import com.nhs99999.ShainKanri.repository.ShainRepository;
import com.nhs99999.ShainKanri.shain.ShainForm;

/**
 * 社員情報のサービスクラス
 * 業務ロジック（検索条件の判定・DB操作の組み合わせ）はここに集約し、
 * Controller は呼び出すだけの薄い層にする。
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
	 * 社員情報を全件取得する
	 * @return 社員情報の一覧
	 */
	@Transactional
	public List<Shain> findAll() {
		return shainRepository.findAll();
	}

	/**
	 * 氏名（部分一致）・部署（完全一致）で社員情報を検索する。
	 * どちらも未入力の場合は全件を返す。
	 * @param keyword 社員名の検索キーワード（部分一致）
	 * @param bushoId 部署ID（完全一致）
	 * @return 検索結果の社員情報一覧
	 */
	@Transactional
	public List<Shain> search(String keyword, Integer bushoId) {
		boolean hasKeyword = StringUtils.hasText(keyword);
		if (!hasKeyword && bushoId == null) {
			// 検索条件が無い場合は全件表示にする
			return shainRepository.findAll();
		}
		// @Query（JPQL）を使ったカスタムクエリで検索する
		return shainRepository.search(hasKeyword ? keyword : null, bushoId);
	}

	/**
	 * 社員IDで社員情報を1件取得する
	 * @param shainId 社員ID
	 * @return 社員情報（存在しない場合はOptional.empty）
	 */
	@Transactional
	public Optional<Shain> findById(Integer shainId) {
		return shainRepository.findById(shainId);
	}

	/**
	 * 社員情報を登録する
	 * @param form 登録する社員情報のフォームデータ
	 */
	@Transactional
	public void save(ShainForm form) {
		Shain shain = new Shain();
		shain.setShainMei(form.getShainMei());
		shain.setMailAddress(form.getMailAddress());
		shain.setPassword(form.getPassword());
		// BushoIdをBushoオブジェクトに変換して設定する
		shain.setBusho(form.getBushoId() != null ? new Busho(form.getBushoId()) : null);
		shain.setYakushoku(form.getYakushoku());
		shain.setNyushaBi(form.getNyushaBi());
		shain.setKyuuyo(form.getKyuuyo());
		shainRepository.save(shain);
	}
	
	/**
	 * 社員情報を更新する
	 * @param shainId 更新対象の社員ID
	 * @param form 更新する社員情報のフォームデータ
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

	/**
	 * 社員情報を削除する
	 * @param shainId 削除対象の社員ID
	 */
	@Transactional
	public void delete(Integer shainId) {
		shainRepository.deleteById(shainId);
	}
}

