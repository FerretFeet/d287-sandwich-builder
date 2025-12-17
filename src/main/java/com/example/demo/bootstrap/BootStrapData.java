package com.example.demo.bootstrap;

import com.example.demo.domain.InhousePart;
import com.example.demo.domain.OutsourcedPart;
import com.example.demo.domain.Part;
import com.example.demo.domain.Product;
import com.example.demo.repositories.OutsourcedPartRepository;
import com.example.demo.repositories.PartRepository;
import com.example.demo.repositories.ProductRepository;
import com.example.demo.service.OutsourcedPartService;
import com.example.demo.service.OutsourcedPartServiceImpl;
import com.example.demo.service.ProductService;
import com.example.demo.service.ProductServiceImpl;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

/**
 *
 *
 *
 *
 */
@Component
public class BootStrapData implements CommandLineRunner {

    private final PartRepository partRepository;
    private final ProductRepository productRepository;

    private final OutsourcedPartRepository outsourcedPartRepository;

    public BootStrapData(PartRepository partRepository, ProductRepository productRepository, OutsourcedPartRepository outsourcedPartRepository) {
        this.partRepository = partRepository;
        this.productRepository = productRepository;
        this.outsourcedPartRepository=outsourcedPartRepository;
    }

    @Override
    public void run(String... args) throws Exception {

        if(partRepository.count() == 0 && productRepository.count() == 0 && outsourcedPartRepository.count() == 0) {

            //part 1
            InhousePart hamslice = new InhousePart();
            hamslice.setName("Slice of Ham");
            hamslice.setInv(100);
            hamslice.setMaxInv(200);
            hamslice.setMinInv(1);
            hamslice.setPrice(0.35);
            hamslice.setId(1);

            partRepository.save(hamslice);

            //part 2
            OutsourcedPart steakstrip = new OutsourcedPart();
            steakstrip.setName("Sirloin Steak Strip");
            steakstrip.setInv(65);
            steakstrip.setMaxInv(180);
            steakstrip.setMinInv(1);
            steakstrip.setPrice(1.05);
            steakstrip.setId(2);
            steakstrip.setCompanyName("Beef Bros Steak");

            outsourcedPartRepository.save(steakstrip);

            //part 3
            InhousePart whitebread = new InhousePart();
            whitebread.setName("Two Slices of White Bread");
            whitebread.setInv(126);
            whitebread.setMaxInv(320);
            whitebread.setMinInv(2);
            whitebread.setPrice(0.10);
            whitebread.setId(4);

            partRepository.save(whitebread);

            //part 4
            OutsourcedPart seedbread = new OutsourcedPart();
            seedbread.setName("Two Slices of Bread Infused with Seeds");
            seedbread.setInv(46);
            seedbread.setMaxInv(120);
            seedbread.setMinInv(2);
            seedbread.setPrice(0.30);
            seedbread.setId(9);
            seedbread.setCompanyName("Bimbo Bakeries");

            outsourcedPartRepository.save(seedbread);

            //part 5
            InhousePart lettuce = new InhousePart();
            lettuce.setName("One leaf of Romaine Lettuce");
            lettuce.setInv(192);
            lettuce.setMaxInv(450);
            lettuce.setMinInv(1);
            lettuce.setPrice(0.10);
            lettuce.setId(6);

            partRepository.save(lettuce);



            Product simplehamsammie = new Product(1, "Ham Sandwich", 3.43, 15);
            productRepository.save(simplehamsammie);

            Product premiehamsammie = new Product(2, "Premium Ham Sandwich", 4.93, 8);
            productRepository.save(premiehamsammie);

            Product simplesteaksammie = new Product(3, "Steak Sandwich", 4.54, 13);
            productRepository.save(simplesteaksammie);

            Product premiesteaksammie = new Product(4, "Premium Steak Sandwich", 5.02, 9);
            productRepository.save(premiesteaksammie);

            Product plaintoast = new Product(5, "Plain White Toast", 0.30, 18);
            productRepository.save(plaintoast);

        }


       /*
        OutsourcedPart o= new OutsourcedPart();
        o.setCompanyName("Western Governors University");
        o.setName("out test");
        o.setInv(5);
        o.setPrice(20.0);
        o.setId(100L);
        outsourcedPartRepository.save(o);
        OutsourcedPart thePart=null;
        List<OutsourcedPart> outsourcedParts=(List<OutsourcedPart>) outsourcedPartRepository.findAll();
        for(OutsourcedPart part:outsourcedParts){
            if(part.getName().equals("out test"))thePart=part;
        }

        System.out.println(thePart.getCompanyName());
        */
        List<OutsourcedPart> outsourcedParts=(List<OutsourcedPart>) outsourcedPartRepository.findAll();
        for(OutsourcedPart part:outsourcedParts){
            System.out.println(part.getName()+" "+part.getCompanyName());
        }

        /*
        Product bicycle= new Product("bicycle",100.0,15);
        Product unicycle= new Product("unicycle",100.0,15);
        productRepository.save(bicycle);
        productRepository.save(unicycle);
        */

        System.out.println("Started in Bootstrap");
        System.out.println("Number of Products"+productRepository.count());
        System.out.println(productRepository.findAll());
        System.out.println("Number of Parts"+partRepository.count());
        System.out.println(partRepository.findAll());

    }
}
