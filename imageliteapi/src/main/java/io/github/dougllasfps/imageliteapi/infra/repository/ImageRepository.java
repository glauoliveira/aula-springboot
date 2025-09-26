package io.github.dougllasfps.imageliteapi.infra.repository;

import io.github.dougllasfps.imageliteapi.domain.entity.Image;
import io.github.dougllasfps.imageliteapi.domain.enums.ImageExtension;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.util.StringUtils;

import java.util.List;

import static io.github.dougllasfps.imageliteapi.infra.repository.specs.GenericSpecs.conjunction;
import static io.github.dougllasfps.imageliteapi.infra.repository.specs.ImageSpecs.*;
import static org.springframework.data.jpa.domain.Specification.anyOf;
import static org.springframework.data.jpa.domain.Specification.where;

public interface ImageRepository extends JpaRepository<Image, String>, JpaSpecificationExecutor<Image> {


    /**
     * @param extension
     * @param query
     * @return SELECT * FROM IMAGEM WHERE 1=1 AND EXTENSION = 'PNG' AND (NAME LIKE 'QUERY' OR TAGS LIKE 'QUERY')
     */
    default List<Image> findByExtesionAndNameOrTagsLike(ImageExtension extension, String query) {

        //Where 1=1
        Specification<Image> spec = where(conjunction());

        if (extension != null) {
            //add in query
            spec = spec.and(extensionEqual(extension));
        }

        // verifica null (nulo) && ""(vazio) && " "(espaço em branco)
        if (StringUtils.hasText(query)) {

            spec = spec.and(anyOf(nameLike(query),tagsLike(query)));
        }
        return findAll(spec);
    }

}
