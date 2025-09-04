package com.example.cql2elm

import kotlinx.io.Source
import org.antlr.v4.kotlinruntime.CharStreams
import org.cqframework.cql.cql2elm.BaseCqlTranslator
import org.cqframework.cql.cql2elm.BaseLibraryManager
import org.cqframework.cql.cql2elm.CqlCompilerOptions
import org.cqframework.cql.cql2elm.ILibrarySourceLoader
import org.cqframework.cql.cql2elm.IModelManager
import org.cqframework.cql.cql2elm.model.Model
import org.cqframework.cql.cql2elm.ucum.UcumService
import org.cqframework.cql.elm.serializing.DefaultElmLibraryReaderProvider
import org.cqframework.cql.elm.serializing.DefaultElmLibraryWriterProvider
import org.cqframework.cql.shared.BigDecimal
import org.hl7.cql.model.ModelIdentifier
import org.hl7.cql.model.NamespaceManager
import org.hl7.elm.r1.VersionedIdentifier
import kotlin.test.Test

class Test {
    @Test
    fun mainTest() {
        println("Platform: ${getPlatform()}")

        val cql = """
            library Test version '1.0.0'
            using FHIR version '4.0.1'
            include FHIRHelpers version '4.0.1' called FHIRHelpers
            context Patient
            define InInitialPopulation: true
            define quantity: 5 'mg/dL'
        """.trimIndent()

        val modelManager = object : IModelManager {
            override fun resolveModel(modelIdentifier: ModelIdentifier): Model {
                error("Not yet implemented")
            }

            override fun resolveModel(modelName: String): Model {
                error("Not yet implemented")
            }

            override fun resolveModel(
                modelName: String, version: String?
            ): Model {
                error("Not yet implemented")
            }

            override fun resolveModelByUri(namespaceUri: String): Model {
                error("Not yet implemented")
            }
        }
        val librarySourceLoader = object : ILibrarySourceLoader {
            override fun getLibrarySource(libraryIdentifier: VersionedIdentifier): Source {
                error("Not yet implemented")
            }
        }
        val ucumService = lazy {
            object : UcumService {
                override fun convert(
                    value: BigDecimal, sourceUnit: String, destUnit: String
                ): BigDecimal {
                    error("Not yet implemented")
                }

                override fun validate(unit: String): String? {
                    // All units will be valid
                    return null
                }
            }
        }
        val libraryManager = BaseLibraryManager(
            modelManager,
            NamespaceManager(),
            librarySourceLoader,
            ucumService,
            CqlCompilerOptions.defaultOptions(),
            mutableMapOf(),
            DefaultElmLibraryReaderProvider
        )
        val translator = BaseCqlTranslator(
            null,
            null,
            CharStreams.fromString(cql),
            libraryManager,
            DefaultElmLibraryWriterProvider
        )
        println(translator.toXml())
    }
}
