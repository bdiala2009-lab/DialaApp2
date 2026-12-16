package diala.b.dialaapp.viewmodel;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import diala.b.dialaapp.model.MyUserTable.MyUser;
import diala.b.dialaapp.repositories.UserRepository;
import com.google.firebase.auth.FirebaseUser;

/**
 * نموذج عرض المستخدمين (UserViewModel)
 * تم تحديثه ليتوافق مع UserRepository الذي يستخدم Firebase
 */
public class UserViewModel extends AndroidViewModel {

    private final UserRepository repository;

    public UserViewModel(@NonNull Application application) {
        super(application);
        repository = new UserRepository(application);
    }

    /**
     * تسجيل مستخدم جديد (Sign Up)
     * تتصل بدالة registerUser في UserRepository
     */
    public LiveData<MyUser> signUpUser(MyUser user) {
        // نستخدم registerUser لأنها الموجودة في UserRepository
        return repository.registerUser(user);
    }

    /**
     * تسجيل الدخول (Sign In)
     * تتصل بدالة login في UserRepository
     */
    public LiveData<MyUser> login(String email, String password) {
        return repository.login(email, password);
    }

    /**
     * جلب المستخدم الحالي المسجل دخوله
     */
    public FirebaseUser getCurrentUser() {
        return repository.getCurrentUser();
    }

    /**
     * تسجيل الخروج
     */
    public void logout() {
        repository.logout();
    }
}