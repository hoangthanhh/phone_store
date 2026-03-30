package com.phone.store.service;

import com.phone.store.dto.request.CategoryRequestDTO;
import com.phone.store.dto.response.CategoryResponseDTO;
import com.phone.store.entity.Category;
import com.phone.store.entity.Product;
import com.phone.store.mapper.CategoryMapper;
import com.phone.store.repository.CategoryRepository;
import com.phone.store.repository.ProductRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CategoryService {

    private final CategoryRepository categoryRepository;
    private final CategoryMapper categoryMapper;
    private final ProductRepository productRepository;

    // 1. Lấy tất cả danh mục
    public List<CategoryResponseDTO> getAllCategories() {
        return categoryRepository.findAll().stream()
                .map(categoryMapper::toResponseDTO)
                .collect(Collectors.toList());
    }

    public Page<CategoryResponseDTO> getCategoriesWithPagination(int page, int size) {
        // 1. Cấu hình Sắp xếp: Trường 'ngayTao', hướng 'DESC' (Giảm dần)
        Sort sort = Sort.by(Sort.Direction.DESC, "ngayTao");

        // 2. Tạo đối tượng Pageable (Lưu ý: Spring tính trang từ 0)
        Pageable pageable = PageRequest.of(page, size, sort);

        // 3. Lấy dữ liệu từ DB
        Page<Category> categoryPage = categoryRepository.findAll(pageable);

        // 4. Map sang DTO bằng Mapper thủ công của bạn
        return categoryPage.map(categoryMapper::toResponseDTO);
    }

    // 2. Lấy chi tiết danh mục theo ID
    public CategoryResponseDTO getCategoryById(String id) {
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy danh mục với mã: " + id));
        return categoryMapper.toResponseDTO(category);
    }

    // 3. Thêm mới
    public CategoryResponseDTO createCategory(CategoryRequestDTO dto) {
        // Kiểm tra trùng mã danh mục trong Database
        if (categoryRepository.existsById(dto.getMaDanhMuc())) {
            throw new RuntimeException("Mã danh mục '" + dto.getMaDanhMuc() + "' đã tồn tại!");
        }

        Category category = categoryMapper.toEntity(dto);
        // Thiết lập ngày tạo thủ công
        category.setNgayTao(LocalDateTime.now());
        return categoryMapper.toResponseDTO(categoryRepository.save(category));
    }

    // 4. Cập nhật danh mục
    public CategoryResponseDTO updateCategory(String id, CategoryRequestDTO dto) {
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy danh mục để cập nhật"));

        // Chỉ cập nhật tên nếu có dữ liệu mới
        if (dto.getTenDanhMuc() != null && !dto.getTenDanhMuc().isBlank()) {
            category.setTenDanhMuc(dto.getTenDanhMuc());
        }

        return categoryMapper.toResponseDTO(categoryRepository.save(category));
    }

    // 5. Xóa danh mục
    @Transactional
    public void deleteCategory(String id) {
        // 1. Kiểm tra tồn tại
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy danh mục để xóa"));

        List<Product> products = category.getProducts();

        if (products != null && !products.isEmpty()) {
            for (Product product : products) {
                product.setCategory(null);
            }
            productRepository.saveAll(products);
        }

        categoryRepository.delete(category);
    }
}