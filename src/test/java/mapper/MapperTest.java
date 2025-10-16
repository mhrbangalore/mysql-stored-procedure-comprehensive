package mapper;

import com.mohan.mysql_stored_procedure_practice.mapper.impl.ProductMapper;
import com.mohan.mysql_stored_procedure_practice.model.Product;
import com.mohan.mysql_stored_procedure_practice.model.ProductDTO;
import com.mohan.mysql_stored_procedure_practice.utils.TestDataUtil;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class MapperTest {

    ProductMapper productMapper;

    @BeforeEach
    void setUp(){
        productMapper = new ProductMapper();
    }

    @Test
    void testThatMapFrom(){
        ProductDTO productDTO = TestDataUtil.createTestProductDTO1();
        Product product = productMapper.mapFrom(productDTO);
        assertThat(product.getName()).isEqualTo(productDTO.getName());
        assertThat(product.getClass()).isEqualTo(Product.class);
    }

    @Test
    void testThatMapTo(){
        Product product = TestDataUtil.createTestProduct1();
        ProductDTO productDTO = productMapper.mapTo(product);
        assertThat(productDTO.getClass()).isEqualTo(ProductDTO.class);
        assertThat(productDTO.getName()).isEqualTo(product.getName());
    }
}
