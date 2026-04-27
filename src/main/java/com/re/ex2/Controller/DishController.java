package com.re.ex2.Controller;

import java.util.Arrays;
import java.util.List;

// File DishController.java:
@Controller
@RequestMapping("/merchant/dish")
public class DishController {

    // API 1: Mở form thêm mới
    @GetMapping("/add")
    public String showAddForm(Model model) {
        // Lấy danh sách nhóm món ăn
        List<String> categories = Arrays.asList("Món chính", "Đồ uống", "Tráng miệng", "Topping");
        model.addAttribute("categories", categories);

        model.addAttribute("dish", new Dish());
        return "dish-add";
    }

    // API 2: Mở form chỉnh sửa
    @GetMapping("/edit")
    public String showEditForm(Model model) {
        // Lặp lại đoạn code lấy danh sách
        List<String> categories = Arrays.asList("Món chính", "Đồ uống", "Tráng miệng", "Topping");
        model.addAttribute("categories", categories);

        model.addAttribute("dish", new Dish("Trà sữa", "Đồ uống"));
        return "dish-edit";
    }

    // API 3: Mở trang tìm kiếm
    @GetMapping("/search")
    public String showSearchPage(Model model) {
        // Lặp lại lần thứ 3...
        List<String> categories = Arrays.asList("Món chính", "Đồ uống", "Tráng miệng", "Topping");
        model.addAttribute("categories", categories);

        return "dish-search";
    }
}

/*
* Phần 1 - Phân tích logic:
Việc lặp lại đoạn code model.addAttribute("categories", ...) ở cả 3 hàm GET đang vi phạm nguyên
*  tắc lập trình nổi tiếng nào? Nếu sau này nhà hàng mở rộng ra 20 trang giao diện đều cần danh
*  sách "Nhóm món ăn" này, rủi ro về mặt bảo trì code là gì?
*
* - vi phạm nguyên tác DRY Dont repeat yourself
* - rủi ro phình to code, lặp lại 1 logic danh sách món ăn quá nhiều, khi sửa đổi phải chỉnh sửa ở
* hơn 20 trang giao diện, phức tạp, rối code
* */

/*
* Phần 2 - Thực thi (Sửa lỗi nghiệp vụ):
Bằng kiến thức về tính năng Method-level @ModelAttribute của Spring MVC, bạn hãy viết lại
* file DishController.java sao cho đoạn code lấy danh sách categories chỉ được viết duy nhất
*  1 lần, nhưng cả 3 trang giao diện (Add, Edit, Search) đều tự động nhận được danh sách này.
*
* - code sửa lại:
*
@Controller
@RequestMapping("/merchant/dish")
public class DishController {
    @ModelAttribute("categories")
    public List<String> getCategories() {
        return Arrays.asList("Món chính", "Đồ uống", "Tráng miệng", "Topping");
    }

    // API 1: Mở form thêm mới
    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("dish", new Dish());
        return "dish-add";
    }

    // API 2: Mở form chỉnh sửa
    @GetMapping("/edit")
    public String showEditForm(Model model) {
        model.addAttribute("dish", new Dish("Trà sữa", "Đồ uống"));
        return "dish-edit";
    }

    // API 3: Mở trang tìm kiếm
    @GetMapping("/search")
    public String showSearchPage(Model model) {
        return "dish-search";
    }
}
* */
