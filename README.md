# Лабораторная работа №21: MVVM

## Цели работы
• Понять принципы паттерна MVVM и его отличие от MVP.

• Научиться выносить логику экрана в ViewModel и работать с состоянием (State/Flow/StateFlow).

• Использовать уже реализованные UseCase/репозитории во ViewModel.

• Реализовать экран на Compose, который «подписывается» на состояние ViewModel и отправляет события.

## Реализовано
1. **Domain** – модель Note, интерфейс NoteRepository, UseCase (GetNotesUseCase, AddNoteUseCase, DeleteNoteUseCase).
2. **Data** – Room: NoteEntity, NoteDao, AppDatabase, маппер, реализация NoteRepositoryImpl.
3. **DI** – модули DatabaseModule, связывание репозитория и UseCase через Hilt.
4. **Presentation**:
   - NotesUiState – состояние экрана (список заметок, загрузка, ошибка).
   - NotesViewModel – @HiltViewModel, использует UseCase, обновляет StateFlow.
   - NotesScreen – подписка на состояние через collectAsStateWithLifecycle(), отображение загрузки/ошибки/списка, вызов методов ViewModel при действиях.

## Скриншоты
[Скринчики](21screenshots.docx)

### Выводы
MVVM позволил чётко отделить UI от бизнес-логики. ViewModel управляет состоянием, Compose-экран просто отображает его и реагирует на пользовательские действия. В сочетании с Clean Architecture и Hilt получилось легко тестируемое, масштабируемое приложение.
