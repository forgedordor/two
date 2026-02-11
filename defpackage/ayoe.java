package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.PersistableBundle;
import android.text.TextUtils;
import com.google.android.apps.messaging.shared.datamodel.action.common.Action;
import com.google.android.apps.messaging.shared.datamodel.action.common.ActionParameters;
import j$.util.Optional;
import j$.util.function.Function$CC;
import java.lang.reflect.Field;
import java.util.Map;
import java.util.function.Function;
import java.util.function.Supplier;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class ayoe {
    public static final cqce a = cqce.g("BugleAction", "ActionSerializer");
    public final fcsu b;
    private final fcsu c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ayoe(fcsu fcsuVar, fcsu fcsuVar2) {
        this.c = fcsuVar;
        this.b = fcsuVar2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static String e(aymo aymoVar) {
        return ayos.b(aymoVar.i());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static Action f(String str, Parcel parcel) throws NoSuchFieldException {
        try {
            Field field = Class.forName(str).getField("CREATOR");
            if (!(field.get(null) instanceof Parcelable.Creator)) {
                throw new NoSuchFieldException(a.a(str, "CREATOR of ", " isn't a Parcelable.Creator<? extends Action>"));
            }
            Parcelable.Creator creator = (Parcelable.Creator) field.get(null);
            if (creator != null) {
                return (Action) creator.createFromParcel(parcel);
            }
            throw new NoSuchFieldException(a.v(str, "Failed to get CREATOR method of "));
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | NoSuchFieldException e) {
            cqbd cqbdVarE = a.e();
            cqbdVarE.I("Upgrade Exception when unparceling");
            cqbdVarE.I(str);
            cqbdVarE.A("Parcel", ayos.c(parcel));
            cqbdVarE.s(e);
            return null;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Bundle a(Action action) {
        Bundle bundle = new Bundle();
        bundle.putString("bundle_action_name", action.getClass().getName());
        bundle.putString("bundle_action_key", action.u);
        bundle.putParcelable("bundle_action_params", action.v.i());
        return bundle;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Action b(String str, String str2, ActionParameters actionParameters) {
        Action actionC = null;
        if (TextUtils.isEmpty(str)) {
            a.r("No className found when unparceling action. Must be parceled via old way.");
            return null;
        }
        if (TextUtils.isEmpty(str2)) {
            cqbd cqbdVarE = a.e();
            cqbdVarE.I("No key found when unparceling");
            cqbdVarE.I(str);
            cqbdVarE.I(". Must be parceled via old way.");
            cqbdVarE.r();
            return null;
        }
        if (actionParameters == null) {
            cqbd cqbdVarE2 = a.e();
            cqbdVarE2.I("No Params found when unparceling");
            cqbdVarE2.I(str);
            cqbdVarE2.I(". Must be parceled via old way.");
            cqbdVarE2.r();
            return null;
        }
        Parcel parcelObtain = Parcel.obtain();
        try {
            try {
                parcelObtain.writeString(str2);
                parcelObtain.writeParcelable(actionParameters, 0);
                parcelObtain.setDataPosition(0);
                try {
                    fcsu fcsuVar = (fcsu) ((Map) ((eyig) this.c).a).get(Class.forName(str));
                    if (fcsuVar == null) {
                        cqbd cqbdVarD = a.d();
                        cqbdVarD.I("No className found when unparceling");
                        cqbdVarD.I(str);
                        cqbdVarD.v(". Must be parceled via old way.");
                        cqbdVarD.r();
                    } else {
                        actionC = ((ayms) fcsuVar.b()).c(parcelObtain);
                    }
                } catch (ClassNotFoundException e) {
                    cqbd cqbdVarD2 = a.d();
                    cqbdVarD2.I("No className found when unparceling");
                    cqbdVarD2.I(str);
                    cqbdVarD2.v(". Must be parceled via old way.");
                    cqbdVarD2.s(e);
                }
                if (actionC != null) {
                    return actionC;
                }
                Action actionF = f(str, parcelObtain);
                cqaz.l(actionF);
                return actionF;
            } catch (RuntimeException e2) {
                e2.addSuppressed(new RuntimeException(a.n(ayos.c(parcelObtain), str, "Unexpected Exception when unparceling ", " with parcel ")));
                throw e2;
            }
        } finally {
            parcelObtain.recycle();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Action c(Bundle bundle) {
        Action actionB = b(bundle.getString("bundle_action_name"), bundle.getString("bundle_action_key"), (ActionParameters) bundle.getParcelable("bundle_action_params"));
        return actionB != null ? actionB : (Action) bundle.getParcelable("bundle_action");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00a1 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Action d(PersistableBundle persistableBundle) {
        Action actionB;
        final String string = persistableBundle.getString("bundle_action_name");
        final String string2 = persistableBundle.getString("bundle_action_key");
        final String string3 = persistableBundle.getString("bundle_action_serialized_params");
        if (string == null) {
            a.r("No className found when unparceling action. Must be parceled via old way.");
        } else {
            if (string2 != null) {
                if (((aooq) this.b.b()).a()) {
                    actionB = (Action) Optional.ofNullable(persistableBundle.getPersistableBundle("persistable_bundle_action_params")).map(new Function() { // from class: ayny
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        /* renamed from: andThen */
                        public final /* synthetic */ Function mo536andThen(Function function) {
                            return Function$CC.$default$andThen(this, function);
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        public final Object apply(Object obj) {
                            return ((PersistableBundle) obj).getPersistableBundle("persistable_bundle_action_params");
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        public final /* synthetic */ Function compose(Function function) {
                            return Function$CC.$default$compose(this, function);
                        }
                    }).map(new aynz()).or(new Supplier() { // from class: ayoa
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Supplier
                        public final Object get() {
                            return Optional.ofNullable((ActionParameters) ayos.a(string3, ActionParameters.class, string));
                        }
                    }).map(new Function() { // from class: ayob
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        /* renamed from: andThen */
                        public final /* synthetic */ Function mo536andThen(Function function) {
                            return Function$CC.$default$andThen(this, function);
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        public final Object apply(Object obj) {
                            return this.a.b(string, string2, ((aymo) obj).i());
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        public final /* synthetic */ Function compose(Function function) {
                            return Function$CC.$default$compose(this, function);
                        }
                    }).orElse(null);
                } else if (string3 == null) {
                    a.r("No byteString found when unparceling action. Must be parceled via old way.");
                } else {
                    ActionParameters actionParameters = (ActionParameters) ayos.a(string3, ActionParameters.class, string);
                    if (actionParameters != null) {
                        actionB = b(string, string2, actionParameters);
                    }
                }
                if (actionB == null) {
                    return actionB;
                }
                String string4 = persistableBundle.getString("action_parcel");
                if (string4 != null) {
                    return (Action) ayos.a(string4, Action.class, "Action");
                }
                a.r("No bytes found when unparceling action the old way");
                return null;
            }
            a.r("No key found when unparceling action. Must be parceled via old way.");
        }
        actionB = null;
        if (actionB == null) {
        }
    }
}
