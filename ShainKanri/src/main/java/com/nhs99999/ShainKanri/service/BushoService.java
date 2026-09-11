package com.nhs99999.ShainKanri.service;

import java.util.List;

import jakarta.transaction.Transactional;

import org.springframework.stereotype.Service;

import com.nhs99999.ShainKanri.entity.Busho;
import com.nhs99999.ShainKanri.repository.BushoRepository;

/**
 * 部署情報のサービスクラス
 * Controller から Repository への直接アクセスを排除するために用意する
 */
@Service
public class BushoService {

	private final BushoRepository bushoRepository;

	/**
	 * コンストラクタでBushoRepositoryを注入する
	 * @param bushoRepository 部署情報のリポジトリ
	 */
	public BushoService(BushoRepository bushoRepository) {
		this.bushoRepository = bushoRepository;
	}

	/**
	 * 部署情報を全件取得する
	 * @return 部署情報の一覧
	 */
	@Transactional
	public List<Busho> findAll() {
		return bushoRepository.findAll();
	}
}
