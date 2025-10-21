package com.test.model

import io.github.honhimw.jddl.anno.TableDef
import org.babyfish.jimmer.sql.Entity
import org.babyfish.jimmer.sql.Id

@Entity
@TableDef
interface Model {
    @Id
    val id: Long

    val name: String

    val test: Boolean

}