package com.nhs99999.ShainKanri.shain;

import java.util.List;

import jakarta.validation.Valid;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import com.nhs99999.ShainKanri.entity.Busho;
import com.nhs99999.ShainKanri.entity.Shain;
import com.nhs99999.ShainKanri.repository.BushoRepository;
import com.nhs99999.ShainKanri.repository.ShainRepository;
import com.nhs99999.ShainKanri.service.ShainService;

/**
 * 社員情報のコントローラクラス
 */
@Controller
public class ShainController {
	/**
	 * 社員情報のサービスクラス
	 */
	private final ShainService shainService;
	/**
	 * 社員リポジトリ
	 */
	private final ShainRepository shainRepository;
	/**
	 * 部署リポジトリ
	 */
	private final BushoRepository bushoRepository;
	
	/**
	 * コンストラクタでShainServiceとShainRepositoryを注入する
	 * @param shainService 社員情報のサービスクラス
	 * @param shainRepository 社員情報のリポジトリ
	 */
	public ShainController(ShainService shainService, ShainRepository shainRepository, BushoRepository bushoRepository)
	{
		this.shainService = shainService;
		this.shainRepository = shainRepository;
		this.bushoRepository = bushoRepository;
	}
	
	/**
	 * 社員情報の一覧画面を表示するメソッド
	 * @return 社員情報の一覧画面のビュー名
	 */
	@GetMapping("/shain/ichiran")
	public String ichiran(Model model) {
		// 社員情報の一覧を取得する
		List<Shain> shainList = shainRepository.findAll();
		// モデルに社員情報の一覧を追加する
		model.addAttribute("shainList", shainList);
		// 社員情報の一覧画面を表示する
		return "shain/ichiran";
	}
	//TODO: 社員一覧のPOST(検索)処理追加
	
	/**
	 * 社員情報の登録画面を表示するメソッド
	 * @param model モデルオブジェクト
	 * @return 社員情報の登録画面のビュー名
	 */
	@GetMapping("/shain/touroku")
	public String touroku(Model model) {
		// 新しいShainFormオブジェクトを作成してモデルに追加する
		model.addAttribute("shainForm", new ShainForm());
		// 部署リストを画面に渡す
		List<Busho> bushoList = bushoRepository.findAll(); // 部署情報を取得する処理に置き換える
		model.addAttribute("bushoList", bushoList);
		// 社員情報の登録画面を表示する
		return "shain/touroku";
	}
	
	/**
	 * 社員情報の登録処理を行うメソッド
	 * @param form 登録する社員情報のフォームデータ
	 * @return 登録後の画面遷移先
	 */
	@PostMapping("/shain/touroku")
	public String touroku(Model model, @Valid ShainForm form, BindingResult result) {

		// 部署リストを画面に渡す
		List<Busho> bushoList = bushoRepository.findAll(); // 部署情報を取得する処理に置き換える
		model.addAttribute("bushoList", bushoList);
		
		if (result.hasErrors()) {
			// バリデーションエラーがある場合は、登録画面に戻す
			return "shain/touroku";
		}
		// 社員情報を登録する
		shainService.save(form);
		// 登録後は、社員一覧画面にリダイレクトする
		return "redirect:/shain/ichiran";
	}
	
	/**
	 * 社員情報の詳細画面を表示するメソッド
	 */
	@GetMapping("/shain/henko")
	public String henko(Model model, Integer shainId) {
		// 社員情報を取得する
		Shain shain = shainRepository.findById(shainId).orElse(null);
		if (shain == null) {
			// 社員情報が存在しない場合は、一覧画面にリダイレクトする
			return "redirect:/shain/ichiran";
		}
		// モデルに社員情報を追加する
		model.addAttribute("shain", shain);
		// 部署リストを画面に渡す
		List<Busho> bushoList = bushoRepository.findAll();
		model.addAttribute("bushoList", bushoList);
		// 社員情報の詳細画面を表示する
		return "shain/henko";
	}
	
	/**
	 * 社員情報の更新処理を行うメソッド
	 */
	@PostMapping("/shain/henko")
	public String henko(Model model, @Valid ShainForm form, BindingResult result, Integer shainId) {
		// 部署リストを画面に渡す
		List<Busho> bushoList = bushoRepository.findAll(); // 部署
		model.addAttribute("bushoList", bushoList);
		// バリデーションエラーがある場合は、詳細画面に戻す
		if (result.hasErrors()) {
			// 社員情報を取得する
			Shain shain = shainRepository.findById(shainId).orElse(null);
			if (shain == null) {
				// 社員情報が存在しない場合は、一覧画面にリダイレクトする
				return "redirect:/shain/ichiran";
			}
			// モデルに社員情報を追加する
			model.addAttribute("shain", shain);
			return "shain/henko";
		}
		// 社員情報を更新する
		shainService.update(shainId, form);
		// 更新後は、社員一覧画面にリダイレクトする
		return "redirect:/shain/ichiran";
	}
	
	/**
	 * 社員情報の削除処理を行うメソッド
	 */
	@GetMapping("/shain/sakujo")
	public String sakujo(Integer shainId) {
		
		// 社員情報を削除する
		shainRepository.deleteById(shainId);
		// 削除後は、社員一覧画面にリダイレクトする
		return "redirect:/shain/ichiran";
	}
		
}
