package n0;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;

/* JADX INFO: loaded from: app/dex/dex_5_72082298.dex */
public abstract class g extends AndroidViewModel {
    private final MutableLiveData<e> errorLiveData;

    public g(@NonNull Application application) {
        super(application);
        this.errorLiveData = new MutableLiveData<>();
    }

    public MutableLiveData a() {
        return this.errorLiveData;
    }
}
