package com.nhs99999.ShainKanri.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.nhs99999.ShainKanri.entity.Busho;

/**
 * 部署情報のリポジトリクラス
 */
@Repository
public interface BushoRepository extends JpaRepository<Busho, Integer> {
	// JpaRepositoryを継承することで、基本的なCRUD操作が利用可能になります。
	// 追加のカスタムクエリメソッドを定義することもできます。

}
