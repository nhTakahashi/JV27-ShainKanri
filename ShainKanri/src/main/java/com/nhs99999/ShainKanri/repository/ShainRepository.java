package com.nhs99999.ShainKanri.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.nhs99999.ShainKanri.entity.Shain;

/**
 * 社員情報のリポジトリクラス
 */
@Repository
public interface ShainRepository extends JpaRepository<Shain, Integer> {
	
	List<Shain> findByBushoBushoId(Integer bushoId); // 部署IDで社員情報を検索するメソッド
	
	Optional<Shain> findByMailAddress(String mailAddress); // メールアドレスで社員情報を検索するメソッド
}

//呼び出し例（Service / Controller 側）
//shainRepository.findAll();          // 全件参照：Read
//shainRepository.save(shain);        // 登録・更新：Create/Update
//shainRepository.deleteById(5);      // 削除：Delete
