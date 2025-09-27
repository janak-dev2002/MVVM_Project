# MVVM Pattern Demo - Android Java

This project demonstrates the **Model-View-ViewModel (MVVM)** architectural pattern in Android development using Java. It's a complete User Profile management app that showcases how to properly structure an Android application using MVVM principles.

## 🏗️ Architecture Overview

The MVVM pattern separates the development of the graphical user interface from the business logic. This project is organized into the following layers:

### 📁 Project Structure

```
app/src/main/java/com/example/mvvmproject/
├── model/
│   └── User.java                    # Data model
├── repository/
│   └── UserRepository.java          # Data access layer
├── viewmodel/
│   └── UserViewModel.java           # Business logic & UI state
├── view/
│   ├── adapter/
│   │   └── UserAdapter.java         # RecyclerView adapter
│   └── dialog/
│       └── UserDialogHelper.java    # Dialog management
└── MainActivity.java                # Main UI controller
```

## 🔄 MVVM Components Explained

### 1. **Model** (`model/`)
- **User.java**: Represents the data structure
- Contains user properties: name, email, age, phone
- Pure data class with getters/setters

### 2. **Repository** (`repository/`)
- **UserRepository.java**: Single source of truth for data
- Handles data operations (CRUD)
- Uses Singleton pattern
- In real apps, would connect to database/network

### 3. **ViewModel** (`viewmodel/`)
- **UserViewModel.java**: Bridge between View and Model
- Manages UI-related data using LiveData
- Handles business logic and validation
- Survives configuration changes
- No direct reference to View components

### 4. **View** (`view/` + `MainActivity.java`)
- **MainActivity.java**: Main UI controller
- **UserAdapter.java**: RecyclerView adapter for user list
- **UserDialogHelper.java**: Manages user input dialogs
- Observes ViewModel's LiveData
- Updates UI based on data changes

## 🌟 Key MVVM Features Demonstrated

### LiveData Observables
- **User List**: `getUsersLiveData()` - Updates RecyclerView
- **Messages**: `getMessageLiveData()` - Shows success/error messages
- **Selected User**: `getSelectedUserLiveData()` - Handles user selection

### Data Binding Flow
1. **User Input** → View captures input via dialogs
2. **View** → Calls ViewModel methods
3. **ViewModel** → Validates and calls Repository
4. **Repository** → Updates data and notifies ViewModel
5. **ViewModel** → Updates LiveData
6. **View** → Observes LiveData and updates UI

## 🚀 Features

- ✅ **View Users**: Display list of users in RecyclerView
- ✅ **Add User**: Add new user with validation
- ✅ **Edit User**: Click to edit existing user
- ✅ **Delete User**: Long press to delete user
- ✅ **Input Validation**: Email format, required fields
- ✅ **Error Handling**: User-friendly error messages
- ✅ **Reactive UI**: Automatic UI updates via LiveData

## 🎯 How to Use

1. **View Users**: Launch app to see the user list
2. **Add User**: Tap the floating action button (+)
3. **Edit User**: Tap on any user card
4. **Delete User**: Long press on any user card
5. **Validation**: Try submitting empty or invalid data to see validation

## 💡 Learning Points

### Why MVVM?
- **Separation of Concerns**: Each layer has specific responsibilities
- **Testability**: Business logic is isolated in ViewModel
- **Maintainability**: Changes in UI don't affect business logic
- **Lifecycle Awareness**: ViewModel survives configuration changes
- **Data Binding**: Automatic UI updates through observables

### Key MVVM Principles Applied
1. **View has no business logic** - Only UI operations
2. **ViewModel has no Android dependencies** - Pure Java business logic
3. **Model is independent** - Can be reused across platforms
4. **One-way data flow** - View observes ViewModel, not vice versa
5. **Reactive programming** - UI reacts to data changes automatically

## 🔧 Dependencies Used

- **RecyclerView**: For displaying user list
- **CardView**: For user item layout
- **CoordinatorLayout**: For floating action button
- **ViewModel**: For managing UI-related data
- **LiveData**: For observable data holder
- **Material Design**: For modern UI components

## 🎨 UI Components

- **RecyclerView**: Displays scrollable list of users
- **FloatingActionButton**: Quick access to add users
- **Material TextInputLayout**: Modern input fields
- **AlertDialog**: User confirmation dialogs
- **CardView**: Elegant user item design

## 🔄 Data Flow Example

```
User clicks FAB → MainActivity.showAddUserDialog()
                ↓
User enters data → UserDialogHelper.onSave()
                ↓
Dialog callback → UserViewModel.addUser()
                ↓
ViewModel validates → UserRepository.addUser()
                ↓
Repository updates → UserViewModel.loadUsers()
                ↓
ViewModel updates LiveData → MainActivity observes change
                ↓
UI automatically updates → RecyclerView shows new user
```

## 🧪 Testing the Pattern

Try these scenarios to understand MVVM:
1. Rotate the device - data persists (ViewModel survives)
2. Add invalid data - see validation in action
3. Observe automatic UI updates when data changes
4. Notice how business logic is separated from UI code

This implementation serves as a complete reference for understanding and implementing the MVVM pattern in Android applications using Java.
