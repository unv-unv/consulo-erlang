package org.intellij.erlang.configuration;

import com.intellij.openapi.options.Configurable;
import consulo.disposer.Disposable;
import consulo.localize.LocalizeValue;
import consulo.options.SimpleConfigurableByProperties;
import consulo.ui.CheckBox;
import consulo.ui.Component;
import consulo.ui.annotation.RequiredUIAccess;
import consulo.ui.layout.VerticalLayout;
import jakarta.inject.Inject;
import jakarta.inject.Provider;

import javax.annotation.Nonnull;

public class ErlangCompilerOptionsConfigurable extends SimpleConfigurableByProperties implements Configurable
{
	private final Provider<ErlangCompilerSettings> myErlangCompilerSettingsProvider;

	@Inject
	public ErlangCompilerOptionsConfigurable(Provider<ErlangCompilerSettings> erlangCompilerSettingsProvider)
	{
		myErlangCompilerSettingsProvider = erlangCompilerSettingsProvider;
	}

	@RequiredUIAccess
	@Nonnull
	@Override
	protected Component createLayout(PropertyBuilder propertyBuilder, Disposable uiDisposable)
	{
		ErlangCompilerSettings settings = myErlangCompilerSettingsProvider.get();

		VerticalLayout layout = VerticalLayout.create();
		CheckBox enableDebugBox = CheckBox.create(LocalizeValue.localizeTODO("Add &debug info"));
		layout.add(enableDebugBox);
		propertyBuilder.add(enableDebugBox, settings::isAddDebugInfoEnabled, settings::setAddDebugInfoEnabled);
		return layout;
	}

	@Override
	public String getDisplayName()
	{
		return "Erlang Compiler";
	}
}
