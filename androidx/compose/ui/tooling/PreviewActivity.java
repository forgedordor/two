package androidx.compose.ui.tooling;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import defpackage.a;
import defpackage.abi;
import defpackage.acy;
import defpackage.fcva;
import defpackage.fdac;
import defpackage.fdad;
import defpackage.fdap;
import defpackage.fdev;
import defpackage.fdgn;
import defpackage.hxd;
import defpackage.kib;
import defpackage.kif;
import defpackage.kig;
import defpackage.kih;
import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class PreviewActivity extends abi {
    private final String a = "PreviewActivity";

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x017e, code lost:
    
        continue;
     */
    @Override // defpackage.abi, defpackage.hl, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected final void onCreate(Bundle bundle) throws IllegalAccessException, NoSuchFieldException, InstantiationException, ClassNotFoundException, SecurityException, IllegalArgumentException, InvocationTargetException {
        String stringExtra;
        String strSubstring;
        Class<?> cls;
        Object objInvoke;
        Object[] array;
        super.onCreate(bundle);
        if ((getApplicationInfo().flags & 2) == 0) {
            Log.d(this.a, "Application is not debuggable. Compose Preview not allowed.");
            finish();
            return;
        }
        Intent intent = getIntent();
        if (intent == null || (stringExtra = intent.getStringExtra("composable")) == null) {
            return;
        }
        String str = this.a;
        Log.d(str, "PreviewActivity has composable ".concat(stringExtra));
        int iP = fdgn.P(stringExtra, '.', 0, 6);
        if (iP == -1) {
            strSubstring = stringExtra;
        } else {
            strSubstring = stringExtra.substring(0, iP);
            strSubstring.getClass();
        }
        String strE = fdgn.E(stringExtra, '.', stringExtra);
        String stringExtra2 = getIntent().getStringExtra("parameterProviderClassName");
        if (stringExtra2 == null) {
            Log.d(this.a, a.a(strE, "Previewing '", "' without a parameter provider."));
            acy.a(this, new hxd(-840626948, true, new kib(strSubstring, strE)));
            return;
        }
        Log.d(str, "Previewing '" + strE + "' with parameter provider: '" + stringExtra2 + '\'');
        try {
            cls = Class.forName(stringExtra2);
        } catch (ClassNotFoundException e) {
            Log.e("PreviewLogger", "Unable to find PreviewProvider '" + stringExtra2 + '\'', e);
        }
        if (!(cls instanceof Class)) {
            cls = null;
        }
        final int intExtra = getIntent().getIntExtra("parameterProviderIndex", -1);
        if (cls != null) {
            try {
                Constructor<?>[] constructors = cls.getConstructors();
                int length = constructors.length;
                Constructor<?> constructor = null;
                int i = 0;
                boolean z = false;
                while (true) {
                    if (i < length) {
                        Constructor<?> constructor2 = constructors[i];
                        if (constructor2.getParameterTypes().length == 0) {
                            if (z) {
                                break;
                            }
                            z = true;
                            constructor = constructor2;
                        }
                        i++;
                    } else if (!z) {
                        break;
                    }
                }
                constructor = null;
                if (constructor == null) {
                    throw new IllegalArgumentException("PreviewParameterProvider constructor can not have parameters");
                }
                constructor.setAccessible(true);
                Object objNewInstance = constructor.newInstance(null);
                objNewInstance.getClass();
                kih kihVar = (kih) objNewInstance;
                if (intExtra < 0) {
                    fdev fdevVarB = kihVar.b();
                    int iA = kihVar.a();
                    Iterator itA = fdevVarB.a();
                    array = new Object[iA];
                    for (int i2 = 0; i2 < iA; i2++) {
                        array[i2] = itA.next();
                    }
                } else {
                    fdev fdevVarB2 = kihVar.b();
                    fdevVarB2.getClass();
                    fdap fdapVar = new fdap() { // from class: fdfi
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdap
                        public final Object invoke(Object obj) {
                            ((Integer) obj).intValue();
                            throw new IndexOutOfBoundsException("Sequence doesn't contain element at index " + intExtra + ".");
                        }
                    };
                    Iterator itA2 = fdevVarB2.a();
                    int i3 = 0;
                    while (true) {
                        if (!itA2.hasNext()) {
                            objInvoke = fdapVar.invoke(Integer.valueOf(intExtra));
                            break;
                        }
                        objInvoke = itA2.next();
                        int i4 = i3 + 1;
                        if (intExtra == i3) {
                            break;
                        } else {
                            i3 = i4;
                        }
                    }
                    List listB = fcva.b(objInvoke);
                    ArrayList arrayList = new ArrayList(fcva.p(listB, 10));
                    for (Object obj : listB) {
                        if (obj != null) {
                            Annotation[] annotations = obj.getClass().getAnnotations();
                            int length2 = annotations.length;
                            int i5 = 0;
                            while (true) {
                                if (i5 >= length2) {
                                    break;
                                }
                                if (annotations[i5] instanceof fdac) {
                                    for (Field field : obj.getClass().getDeclaredFields()) {
                                        if (field.getType().isPrimitive()) {
                                            Field declaredField = obj.getClass().getDeclaredField(field.getName());
                                            declaredField.setAccessible(true);
                                            obj = declaredField.get(obj);
                                        }
                                    }
                                    throw new NoSuchElementException("Array contains no element matching the predicate.");
                                }
                                i5++;
                            }
                        }
                        arrayList.add(obj);
                    }
                    array = arrayList.toArray(new Object[0]);
                }
            } catch (fdad unused) {
                throw new IllegalStateException("Deploying Compose Previews with PreviewParameterProvider arguments requires adding a dependency to the kotlin-reflect library.\nConsider adding 'debugImplementation \"org.jetbrains.kotlin:kotlin-reflect:$kotlin_version\"' to the module's build.gradle.");
            }
        } else {
            array = new Object[0];
        }
        if (array.length > 1) {
            acy.a(this, new hxd(-861939235, true, new kif(array, strSubstring, strE)));
        } else {
            acy.a(this, new hxd(-1901447514, true, new kig(strSubstring, strE, array)));
        }
    }
}
