package com.example.notepad.presentation.note;

import androidx.lifecycle.SavedStateHandle;
import com.example.notepad.data.repository.NoteRepository;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Provider;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
@Generated(
    value = "dagger.internal.codegen.ComponentProcessor",
    comments = "https://dagger.dev"
)
@SuppressWarnings({
    "unchecked",
    "rawtypes",
    "KotlinInternal",
    "KotlinInternalInJava",
    "cast",
    "deprecation",
    "nullness:initialization.field.uninitialized"
})
public final class NoteViewModel_Factory implements Factory<NoteViewModel> {
  private final Provider<NoteRepository> repoProvider;

  private final Provider<SavedStateHandle> savedStateHandleProvider;

  public NoteViewModel_Factory(Provider<NoteRepository> repoProvider,
      Provider<SavedStateHandle> savedStateHandleProvider) {
    this.repoProvider = repoProvider;
    this.savedStateHandleProvider = savedStateHandleProvider;
  }

  @Override
  public NoteViewModel get() {
    return newInstance(repoProvider.get(), savedStateHandleProvider.get());
  }

  public static NoteViewModel_Factory create(Provider<NoteRepository> repoProvider,
      Provider<SavedStateHandle> savedStateHandleProvider) {
    return new NoteViewModel_Factory(repoProvider, savedStateHandleProvider);
  }

  public static NoteViewModel newInstance(NoteRepository repo, SavedStateHandle savedStateHandle) {
    return new NoteViewModel(repo, savedStateHandle);
  }
}
