package defpackage;

import android.net.Uri;
import com.google.android.libraries.compose.tenor.rest.CategoriesResponse;
import com.google.android.libraries.compose.tenor.rest.Category;
import com.google.android.libraries.compose.tenor.rest.RegisterShareResponse;
import com.google.android.libraries.compose.tenor.rest.SearchSuggestionsResponse;
import com.google.android.libraries.compose.tenor.rest.TenorRepository;
import java.util.ArrayList;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dpbj implements doam {
    public static final dpbb a = new dpbb();
    public final TenorRepository b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dpbj(String str, String str2) {
        this.b = new TenorRepository(str, str2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.doam
    public final Uri a(String str) {
        Uri uriBuild = Uri.parse("https://reportingwidget.google.com/widget/49?").buildUpon().appendQueryParameter("cid", str).appendQueryParameter("url", str).build();
        uriBuild.getClass();
        return uriBuild;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.doam
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(String str, int i, fcxy fcxyVar) throws Throwable {
        dpbc dpbcVar;
        if (fcxyVar instanceof dpbc) {
            dpbcVar = (dpbc) fcxyVar;
            int i2 = dpbcVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                dpbcVar.c = i2 - Integer.MIN_VALUE;
            } else {
                dpbcVar = new dpbc(this, fcxyVar);
            }
        }
        Object objC = dpbcVar.a;
        fcyl fcylVar = fcyl.a;
        int i3 = dpbcVar.c;
        if (i3 == 0) {
            fctl.b(objC);
            fdkf<SearchSuggestionsResponse> fdkfVarAutoCompleteSearch = this.b.autoCompleteSearch(str, i);
            dpbcVar.c = 1;
            objC = fdkfVarAutoCompleteSearch.c(dpbcVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
        }
        return ((SearchSuggestionsResponse) objC).getResults();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.doam
    public final /* synthetic */ Object c(String str, fcxy fcxyVar) {
        return doak.a(this, str, fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.doam
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(fcxy fcxyVar) throws Throwable {
        dpbe dpbeVar;
        if (fcxyVar instanceof dpbe) {
            dpbeVar = (dpbe) fcxyVar;
            int i = dpbeVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                dpbeVar.c = i - Integer.MIN_VALUE;
            } else {
                dpbeVar = new dpbe(this, fcxyVar);
            }
        }
        Object objC = dpbeVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = dpbeVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            fdkf<CategoriesResponse> categories = this.b.getCategories();
            dpbeVar.c = 1;
            objC = categories.c(dpbeVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
        }
        List<Category> tags = ((CategoriesResponse) objC).getTags();
        ArrayList arrayList = new ArrayList(fcva.p(tags, 10));
        for (Category category : tags) {
            arrayList.add(new doan(category.getName(), category.getSearchterm(), category.getImage()));
        }
        return arrayList;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.doam
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(String str, fcxy fcxyVar) throws Throwable {
        dpbf dpbfVar;
        if (fcxyVar instanceof dpbf) {
            dpbfVar = (dpbf) fcxyVar;
            int i = dpbfVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                dpbfVar.c = i - Integer.MIN_VALUE;
            } else {
                dpbfVar = new dpbf(this, fcxyVar);
            }
        }
        Object objC = dpbfVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = dpbfVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            fdkf<RegisterShareResponse> fdkfVarRegisterShare = this.b.registerShare(str);
            dpbfVar.c = 1;
            objC = fdkfVarRegisterShare.c(dpbfVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
        }
        String status = ((RegisterShareResponse) objC).getStatus();
        if (fdbq.f(status, "ok")) {
            return fctx.a;
        }
        throw new IllegalStateException(a.a(status, "Failed to register share (status \"", "\")"));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.doam
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(CharSequence charSequence, fcxy fcxyVar) throws Throwable {
        dpbg dpbgVar;
        if (fcxyVar instanceof dpbg) {
            dpbgVar = (dpbg) fcxyVar;
            int i = dpbgVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                dpbgVar.c = i - Integer.MIN_VALUE;
            } else {
                dpbgVar = new dpbg(this, fcxyVar);
            }
        }
        Object objC = dpbgVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = dpbgVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            fdkf fdkfVarSearchSuggestions$default = TenorRepository.searchSuggestions$default(this.b, charSequence.toString(), 0, 2, null);
            dpbgVar.c = 1;
            objC = fdkfVarSearchSuggestions$default.c(dpbgVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
        }
        return ((SearchSuggestionsResponse) objC).getResults();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.doam
    public final Object g(String str, fcxy fcxyVar) {
        dpbb dpbbVar = a;
        return dpbbVar.a(this.b.searchGifs(str), new dpbh(dpbbVar), fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.doam
    public final Object h(String str, fcxy fcxyVar) {
        dpbb dpbbVar = a;
        return dpbbVar.a(this.b.searchStickers(str), new dpbi(dpbbVar), fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.doam
    public final Object i() {
        return fctx.a;
    }
}
