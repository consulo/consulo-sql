package consulo.sql.impl.configurable;

import consulo.annotation.component.ExtensionImpl;
import consulo.configurable.ProjectConfigurable;
import consulo.configurable.StandardConfigurableIds;
import consulo.language.editor.ui.setting.PerFileConfigurableBase;
import consulo.language.version.LanguageVersion;
import consulo.localize.LocalizeValue;
import consulo.project.Project;
import jakarta.inject.Inject;
import org.jspecify.annotations.Nullable;

/**
 * @author VISTALL
 * @since 2026-05-03
 */
@ExtensionImpl
public class SqlDialectConfigurable extends PerFileConfigurableBase<LanguageVersion> implements ProjectConfigurable {
    @Inject
    public SqlDialectConfigurable(Project project, SqlDialectService mappings) {
        super(project, mappings);
    }

    @Override
    protected LocalizeValue getValueText(LanguageVersion languageVersion) {
        return LocalizeValue.of(languageVersion.getName());
    }

    @Override
    public String getId() {
        return "sql.editor";
    }

    @Override
    public @Nullable String getParentId() {
        return StandardConfigurableIds.EDITOR_GROUP;
    }

    @Override
    public LocalizeValue getDisplayName() {
        return LocalizeValue.localizeTODO("SQL & SQL Dialects");
    }
}
