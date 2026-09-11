package com.nhs99999.ShainKanri.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.nhs99999.ShainKanri.entity.Shain;

/**
 * 社員情報のリポジトリクラス
 */
@Repository
public interface ShainRepository extends JpaRepository<Shain, Integer> {
	
	List<Shain> findByBushoBushoId(Integer bushoId); // 部署IDで社員情報を検索するメソッド（完全一致）
	
	Optional<Shain> findByMailAddress(String mailAddress); // メールアドレスで社員情報を検索するメソッド
	
	// 派生クエリ：社員名の部分一致検索（メソッド名からSQLを自動生成）
	List<Shain> findByShainMeiContaining(String keyword);
	
	// 派生クエリ：社員名の部分一致 かつ 部署IDの完全一致
	List<Shain> findByShainMeiContainingAndBushoBushoId(String keyword, Integer bushoId);
	
	/**
	 * @Query（JPQL）による検索。
	 * キーワード・部署IDのどちらか一方だけが指定された場合にも対応できるよう、
	 * パラメータがnullのときは条件を無視するように記述している。
	 */
	@Query("SELECT s FROM Shain s WHERE "
			+ "(:keyword IS NULL OR s.shainMei LIKE %:keyword%) "
			+ "AND (:bushoId IS NULL OR s.busho.bushoId = :bushoId)")
	List<Shain> search(@Param("keyword") String keyword, @Param("bushoId") Integer bushoId);
}

//呼び出し例（Service / Controller 側）
//shainRepository.findAll();          // 全件参照：Read
//shainRepository.save(shain);        // 登録・更新：Create/Update
//shainRepository.deleteById(5);      // 削除：Delete
