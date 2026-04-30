package com.example.notepad.data.repository;

import com.example.notepad.data.local.dao.NoteDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Provider;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;

@ScopeMetadata("javax.inject.Singleton")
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
public final class NoteRepository_Factory implements Factory<NoteRepository> {
  private final Provider<NoteDao> daoProvider;

  public NoteRepository_Factory(Provider<NoteDao> daoProvider) {
    this.daoProvider = daoProvider;
  }

  @Override
  public NoteRepository get() {
    return newInstance(daoProvider.get());
  }

  public static NoteRepository_Factory create(Provider<NoteDao> daoProvider) {
    return new NoteRepository_Factory(daoProvider);
  }

  public static NoteRepository newInstance(NoteDao dao) {
    return new NoteRepository(dao);
  }
}
