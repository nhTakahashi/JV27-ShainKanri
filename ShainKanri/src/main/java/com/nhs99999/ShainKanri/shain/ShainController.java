package com.nhs99999.ShainKanri.shain;

import java.util.List;

import jakarta.validation.Valid;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.nhs99999.ShainKanri.entity.Busho;
import com.nhs99999.ShainKanri.entity.Shain;
import com.nhs99999.ShainKanri.service.BushoService;
import com.nhs99999.ShainKanri.service.ShainService;

/**
 * 社員情報のコントローラクラス
 * URLマッピングとModelへの詰め替え、遷移先ビュー名の決定のみを担当し、
 * 業務ロジック・DB操作はServiceに委譲する（薄いController）。
 */
@Controller
public class ShainController {
	/**
	 * 社員情報のサービスクラス
	 */
	private final ShainService shainService;
	/**
	 * 部署情報のサービスクラス
	 */
	private final BushoService bushoService;
	
	/**
	 * コンストラクタでShainServiceとBushoServiceを注入する
	 * @param shainService 社員情報のサービスクラス
	 * @param bushoService 部署情報のサービスクラス
	 */
	public ShainController(ShainService shainService, BushoService bushoService)
	{
		this.shainService = shainService;
		this.bushoService = bushoService;
	}
	
	/**
	 * 社員情報の一覧画面を表示するメソッド（検索条件付き）
	 * @param keyword 社員名の検索キーワード（部分一致・任意）
	 * @param bushoId 部署ID（完全一致・任意）
	 * @return 社員情報の一覧画面のビュー名
	 */
	@GetMapping("/shain/ichiran")
	public String ichiran(Model model,
			@RequestParam(required = false) String keyword,
			@RequestParam(required = false) Integer bushoId) {
		// 検索条件に応じた社員情報の一覧を取得する
		List<Shain> shainList = shainService.search(keyword, bushoId);
		model.addAttribute("shainList", shainList);
		// 検索条件を画面に戻す（入力保持のため）
		model.addAttribute("keyword", keyword);
		model.addAttribute("bushoId", bushoId);
		// 部署の選択肢を画面に渡す
		model.addAttribute("bushoList", bushoService.findAll());
		// 社員情報の一覧画面を表示する
		return "shain/ichiran";
	}
	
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
		List<Busho> bushoList = bushoService.findAll();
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
		List<Busho> bushoList = bushoService.findAll();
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
		Shain shain = shainService.findById(shainId).orElse(null);
		if (shain == null) {
			// 社員情報が存在しない場合は、一覧画面にリダイレクトする
			return "redirect:/shain/ichiran";
		}
		// モデルに社員情報を追加する
		model.addAttribute("shain", shain);
		// 部署リストを画面に渡す
		List<Busho> bushoList = bushoService.findAll();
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
		List<Busho> bushoList = bushoService.findAll();
		model.addAttribute("bushoList", bushoList);
		// バリデーションエラーがある場合は、詳細画面に戻す
		if (result.hasErrors()) {
			// 社員情報を取得する
			Shain shain = shainService.findById(shainId).orElse(null);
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
		shainService.delete(shainId);
		// 削除後は、社員一覧画面にリダイレクトする
		return "redirect:/shain/ichiran";
	}
		
}

