package com.totebagz.repo;
import com.totebagz.model.ShopOrder; import org.springframework.data.jpa.repository.JpaRepository; import java.util.List;
public interface OrderRepository extends JpaRepository<ShopOrder,Long>{List<ShopOrder> findByCustomerIdOrderByCreatedAtDesc(Long id);}
