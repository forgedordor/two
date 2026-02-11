package defpackage;

import java.lang.annotation.Annotation;
import java.lang.invoke.MethodHandles;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class fhdw implements InvocationHandler {
    final /* synthetic */ Class a;
    final /* synthetic */ fhdy b;
    private final fhdq c = fhdq.a;
    private final Object[] d = new Object[0];

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fhdw(fhdy fhdyVar, Class cls) {
        this.a = cls;
        this.b = fhdyVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:161:0x0305, code lost:
    
        r5 = r14.responseType();
     */
    /* JADX WARN: Code restructure failed: missing block: B:162:0x030b, code lost:
    
        if (r5 == defpackage.fezh.class) goto L186;
     */
    /* JADX WARN: Code restructure failed: missing block: B:164:0x030f, code lost:
    
        if (r5 == defpackage.fhdv.class) goto L184;
     */
    /* JADX WARN: Code restructure failed: missing block: B:166:0x0319, code lost:
    
        if (r1.c.equals("HEAD") == false) goto L172;
     */
    /* JADX WARN: Code restructure failed: missing block: B:168:0x0321, code lost:
    
        if (java.lang.Void.class.equals(r5) == false) goto L170;
     */
    /* JADX WARN: Code restructure failed: missing block: B:171:0x032d, code lost:
    
        throw defpackage.fhef.b(r21, "HEAD method must use Void as response type.", new java.lang.Object[0]);
     */
    /* JADX WARN: Code restructure failed: missing block: B:173:0x0332, code lost:
    
        r5 = r3.b(r5, r21.getAnnotations());
     */
    /* JADX WARN: Code restructure failed: missing block: B:174:0x0336, code lost:
    
        r6 = r3.b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:175:0x0338, code lost:
    
        if (r4 != false) goto L177;
     */
    /* JADX WARN: Code restructure failed: missing block: B:176:0x033a, code lost:
    
        r4 = new defpackage.fhcd(r1, r6, r5, r14);
     */
    /* JADX WARN: Code restructure failed: missing block: B:177:0x0340, code lost:
    
        if (r8 == false) goto L179;
     */
    /* JADX WARN: Code restructure failed: missing block: B:178:0x0342, code lost:
    
        r4 = new defpackage.fhcf(r1, r6, r5, r14);
     */
    /* JADX WARN: Code restructure failed: missing block: B:179:0x0348, code lost:
    
        r4 = new defpackage.fhce(r1, r6, r5, r14);
     */
    /* JADX WARN: Code restructure failed: missing block: B:180:0x034d, code lost:
    
        r3.a.put(r21, r4);
        r8 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:181:0x0355, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:183:0x0363, code lost:
    
        throw defpackage.fhef.c(r21, r0, "Unable to create converter for %s", r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:185:0x036d, code lost:
    
        throw defpackage.fhef.b(r21, "Response must include generic type (e.g., Response<String>)", new java.lang.Object[0]);
     */
    /* JADX WARN: Code restructure failed: missing block: B:187:0x0393, code lost:
    
        throw defpackage.fhef.b(r21, "'" + defpackage.fhef.a(r5).getName() + "' is not a valid response body type. Did you mean ResponseBody?", new java.lang.Object[0]);
     */
    /* JADX WARN: Code restructure failed: missing block: B:189:0x0398, code lost:
    
        r0 = new java.lang.StringBuilder("Could not locate call adapter for ");
        r0.append(r10);
        r0.append(".\n  Tried:");
        r1 = r3.e;
        r3 = r1.size();
     */
    /* JADX WARN: Code restructure failed: missing block: B:190:0x03ab, code lost:
    
        if (r6 >= r3) goto L238;
     */
    /* JADX WARN: Code restructure failed: missing block: B:191:0x03ad, code lost:
    
        r0.append("\n   * ");
        r0.append(((defpackage.fhbl) r1.get(r6)).getClass().getName());
        r6 = r6 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:193:0x03cf, code lost:
    
        throw new java.lang.IllegalArgumentException(r0.toString());
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r15v1, types: [int] */
    /* JADX WARN: Type inference failed for: r15v3 */
    @Override // java.lang.reflect.InvocationHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invoke(Object obj, Method method, Object[] objArr) {
        Type genericReturnType;
        boolean z;
        Type typeH;
        int i;
        Object[] objArr2 = objArr;
        if (method.getDeclaringClass() == Object.class) {
            return method.invoke(this, objArr2);
        }
        if (objArr2 == null) {
            objArr2 = this.d;
        }
        int i2 = -1;
        boolean z2 = true;
        boolean z3 = false;
        if (method.isDefault()) {
            fhdq fhdqVar = this.c;
            Class cls = this.a;
            Constructor constructor = fhdqVar.b;
            return (constructor != null ? iy$$ExternalSyntheticApiModelOutline1.m518m(constructor.newInstance(cls, -1)) : MethodHandles.lookup()).unreflectSpecial(method, cls).bindTo(obj).invokeWithArguments(objArr2);
        }
        fhdy fhdyVar = this.b;
        Map map = fhdyVar.a;
        fhdz fhdzVar = (fhdz) map.get(method);
        if (fhdzVar == null) {
            synchronized (map) {
                fhdzVar = (fhdz) map.get(method);
                if (fhdzVar == null) {
                    fhdt fhdtVar = new fhdt(fhdyVar, method);
                    Annotation[] annotationArr = fhdtVar.c;
                    int length = annotationArr.length;
                    int i3 = 0;
                    while (i3 < length) {
                        Annotation annotation = annotationArr[i3];
                        if (annotation instanceof fher) {
                            fhdtVar.b("DELETE", ((fher) annotation).a(), z3);
                        } else if (annotation instanceof fhev) {
                            fhdtVar.b("GET", ((fhev) annotation).a(), z3);
                        } else if (annotation instanceof fhew) {
                            fhdtVar.b("HEAD", ((fhew) annotation).a(), z3);
                        } else if (annotation instanceof fhfd) {
                            fhdtVar.b("PATCH", ((fhfd) annotation).a(), z2);
                        } else if (annotation instanceof fhfe) {
                            fhdtVar.b("POST", ((fhfe) annotation).a(), z2);
                        } else if (annotation instanceof fhff) {
                            fhdtVar.b("PUT", ((fhff) annotation).a(), z2);
                        } else if (annotation instanceof fhfc) {
                            fhdtVar.b("OPTIONS", ((fhfc) annotation).a(), z3);
                        } else if (annotation instanceof fhex) {
                            fhex fhexVar = (fhex) annotation;
                            fhdtVar.b(fhexVar.a(), fhexVar.b(), fhexVar.c());
                        } else {
                            if (annotation instanceof fhfa) {
                                String[] strArrA = ((fhfa) annotation).a();
                                int length2 = strArrA.length;
                                if (length2 == 0) {
                                    throw fhef.b(fhdtVar.b, "@Headers annotation is empty.", new Object[0]);
                                }
                                feyl feylVar = new feyl();
                                for (?? r15 = z3; r15 < length2; r15++) {
                                    String str = strArrA[r15];
                                    int iIndexOf = str.indexOf(58);
                                    if (iIndexOf != i2 && iIndexOf != 0) {
                                        int i4 = i2;
                                        if (iIndexOf != str.length() - 1) {
                                            String strSubstring = str.substring(0, iIndexOf);
                                            String strTrim = str.substring(iIndexOf + 1).trim();
                                            if (ffho.a.equalsIgnoreCase(strSubstring)) {
                                                try {
                                                    Pattern pattern = feyt.a;
                                                    fhdtVar.t = feys.a(strTrim);
                                                } catch (IllegalArgumentException e) {
                                                    throw fhef.c(fhdtVar.b, e, "Malformed content type: %s", strTrim);
                                                }
                                            } else {
                                                feylVar.e(strSubstring, strTrim);
                                            }
                                            i2 = i4;
                                        }
                                    }
                                    throw fhef.b(fhdtVar.b, "@Headers value must be in the form \"Name: Value\". Found: \"%s\"", str);
                                }
                                i = i2;
                                fhdtVar.s = feylVar.b();
                            } else {
                                i = i2;
                                if (annotation instanceof fhfb) {
                                    if (fhdtVar.p) {
                                        throw fhef.b(fhdtVar.b, "Only one encoding annotation is allowed.", new Object[0]);
                                    }
                                    fhdtVar.q = true;
                                } else if (!(annotation instanceof fheu)) {
                                    continue;
                                } else {
                                    if (fhdtVar.q) {
                                        throw fhef.b(fhdtVar.b, "Only one encoding annotation is allowed.", new Object[0]);
                                    }
                                    fhdtVar.p = true;
                                }
                            }
                            i3++;
                            i2 = i;
                            z2 = true;
                            z3 = false;
                        }
                        i = i2;
                        i3++;
                        i2 = i;
                        z2 = true;
                        z3 = false;
                    }
                    if (fhdtVar.n == null) {
                        throw fhef.b(fhdtVar.b, "HTTP method annotation is required (e.g., @GET, @POST, etc.).", new Object[0]);
                    }
                    if (!fhdtVar.o) {
                        if (fhdtVar.q) {
                            throw fhef.b(fhdtVar.b, "Multipart can only be specified on HTTP methods with request body (e.g., @POST).", new Object[0]);
                        }
                        if (fhdtVar.p) {
                            throw fhef.b(fhdtVar.b, "FormUrlEncoded can only be specified on HTTP methods with request body (e.g., @POST).", new Object[0]);
                        }
                    }
                    Annotation[][] annotationArr2 = fhdtVar.d;
                    int length3 = annotationArr2.length;
                    fhdtVar.v = new fhdn[length3];
                    int i5 = length3 - 1;
                    int i6 = 0;
                    while (i6 < length3) {
                        fhdtVar.v[i6] = fhdtVar.a(i6, fhdtVar.e[i6], annotationArr2[i6], i6 == i5);
                        i6++;
                    }
                    if (fhdtVar.r == null && !fhdtVar.m) {
                        throw fhef.b(fhdtVar.b, "Missing either @%s URL or @Url parameter.", fhdtVar.n);
                    }
                    if (fhdtVar.p) {
                        if (!fhdtVar.f) {
                            throw fhef.b(fhdtVar.b, "Form-encoded method must contain at least one @Field.", new Object[0]);
                        }
                    } else if (!fhdtVar.q && !fhdtVar.o && fhdtVar.h) {
                        throw fhef.b(fhdtVar.b, "Non-body HTTP method cannot contain @Body.", new Object[0]);
                    }
                    if (fhdtVar.q && !fhdtVar.g) {
                        throw fhef.b(fhdtVar.b, "Multipart method must contain at least one @Part.", new Object[0]);
                    }
                    fhdu fhduVar = new fhdu(fhdtVar);
                    Type genericReturnType2 = method.getGenericReturnType();
                    if (fhef.o(genericReturnType2)) {
                        throw fhef.b(method, "Method return type must not include a type variable or wildcard: %s", genericReturnType2);
                    }
                    if (genericReturnType2 == Void.TYPE) {
                        throw fhef.b(method, "Service methods cannot return void.", new Object[0]);
                    }
                    boolean z4 = fhduVar.k;
                    Annotation[] annotations = method.getAnnotations();
                    if (z4) {
                        Type type = ((ParameterizedType) method.getGenericParameterTypes()[r8.length - 1]).getActualTypeArguments()[0];
                        if (type instanceof WildcardType) {
                            type = ((WildcardType) type).getLowerBounds()[0];
                        }
                        if (fhef.a(type) == fhdv.class && (type instanceof ParameterizedType)) {
                            typeH = fhef.h(0, (ParameterizedType) type);
                            z = true;
                        } else {
                            typeH = type;
                            z = false;
                        }
                        genericReturnType = new fhed(null, fhbk.class, typeH);
                        if (!fhef.p(annotations, fhea.class)) {
                            int length4 = annotations.length;
                            Annotation[] annotationArr3 = new Annotation[length4 + 1];
                            annotationArr3[0] = fheb.a;
                            System.arraycopy(annotations, 0, annotationArr3, 1, length4);
                            annotations = annotationArr3;
                        }
                    } else {
                        genericReturnType = method.getGenericReturnType();
                        z = false;
                    }
                    try {
                        genericReturnType.getClass();
                        annotations.getClass();
                        List list = fhdyVar.e;
                        int iIndexOf2 = list.indexOf(null) + 1;
                        int size = list.size();
                        int i7 = iIndexOf2;
                        while (true) {
                            if (i7 >= size) {
                                break;
                            }
                            fhbm<?, ?> fhbmVar = ((fhbl) list.get(i7)).get(genericReturnType, annotations, fhdyVar);
                            if (fhbmVar != null) {
                                break;
                            }
                            i7++;
                        }
                    } catch (RuntimeException e2) {
                        throw fhef.c(method, e2, "Unable to create call adapter for %s", genericReturnType);
                    }
                }
            }
        }
        return fhdzVar.b(objArr2);
    }
}
