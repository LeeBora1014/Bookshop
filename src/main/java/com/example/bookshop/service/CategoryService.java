package com.example.bookshop.service;

import com.example.bookshop.dto.CategoryDTO;
import com.example.bookshop.dto.ProductDTO;
import com.example.bookshop.dto.UserDTO;
import com.example.bookshop.entity.Category;
import com.example.bookshop.entity.Product;
import com.example.bookshop.entity.UserMember;
import com.example.bookshop.repository.CategoryRepository;
import com.example.bookshop.repository.ProductRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.modelmapper.ModelMapper;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
@RequiredArgsConstructor
@Log4j2
public class CategoryService {

    private final CategoryRepository categoryRepository;
    private final ProductRepository productRepository;
    private final ModelMapper modelMapper;

    //전체 카테고리 갖고 오기
    public List<CategoryDTO> allCategoryList(){

        List<Category> categoryList = categoryRepository.findAll();

        List<CategoryDTO> categoryDTOList = categoryList.stream()
                .map(category -> modelMapper.map(category, CategoryDTO.class))
                .collect(Collectors.toList());


        return categoryDTOList;

    }

    //아이디로 카테고리 갖고 오기
    public CategoryDTO findCategoryId(Long cno){

        Category category = categoryRepository.findById(cno)
                .orElseThrow(EntityNotFoundException::new);

        CategoryDTO categoryDTO = CategoryDTO.of(category);

        return categoryDTO;

    }


    //카테고리 등록
    public CategoryDTO register (String cname){


        CategoryDTO categoryDTO = new CategoryDTO();

        categoryDTO.setCname(cname);

        Category category = Category.of(categoryDTO);

        Category category1 = categoryRepository.findByCname(category.getCname());

        if (category1 == null){

            categoryRepository.save(category);

            return categoryDTO;
        }


        return null;

    }

    public CategoryDTO modify(String cname, String cname1) {

        //데이터베이스에서 저장된 이름을 갖고 와서
        //수정 입력창에서 받은 이름을
        //데이터베이스에 저장

        Category category = categoryRepository.findByCname(cname1);


        if (category.getCname().equals(cname)){

            return null;

        } else {
            category.setCname(cname);
            categoryRepository.save(category);

            CategoryDTO categoryDTO = CategoryDTO.of(category);

            return categoryDTO;
        }

    }

    public String remove(String cname) {


        List<Product> productList = productRepository.findByCategory_Cname(cname);
        if (productList == null || productList.size() == 0){
            Category category = categoryRepository.findByCname(cname);

            if (category == null){
                throw new IllegalStateException("카테고리를 찾을 수 없습니다.");
            }
            categoryRepository.deleteById(category.getCno());
            return "delete";

        } else {
            return null;
        }
    }




}
