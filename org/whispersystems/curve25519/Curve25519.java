package org.whispersystems.curve25519;

/* compiled from: PG */
/* loaded from: classes6.dex */
public class Curve25519 {
    public static final String BEST = "best";
    public static final String J2ME = "j2me";
    public static final String JAVA = "java";
    public static final String NATIVE = "native";
    private final Curve25519Provider provider;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private Curve25519(Curve25519Provider curve25519Provider) {
        this.provider = curve25519Provider;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static Curve25519Provider constructClass(String str, SecureRandomProvider secureRandomProvider) throws ClassNotFoundException {
        char c;
        Class<?> cls;
        try {
            switch (str.hashCode()) {
                case -1052618729:
                    if (!str.equals(NATIVE)) {
                        c = 65535;
                        break;
                    } else {
                        c = 0;
                        break;
                    }
                case 3020260:
                    if (str.equals(BEST)) {
                        c = 3;
                        break;
                    }
                    break;
                case 3209376:
                    if (str.equals(J2ME)) {
                        c = 2;
                        break;
                    }
                    break;
                case 3254818:
                    if (str.equals(JAVA)) {
                        c = 1;
                        break;
                    }
                    break;
            }
            if (c == 0) {
                cls = Class.forName("org.whispersystems.curve25519.NativeCurve25519Provider");
            } else if (c == 1) {
                cls = Class.forName("org.whispersystems.curve25519.JavaCurve25519Provider");
            } else if (c == 2) {
                cls = Class.forName("org.whispersystems.curve25519.J2meCurve25519Provider");
            } else {
                if (c != 3) {
                    throw new NoSuchProviderException("No such provider");
                }
                cls = Class.forName("org.whispersystems.curve25519.OpportunisticCurve25519Provider");
            }
            Curve25519Provider curve25519Provider = (Curve25519Provider) cls.newInstance();
            if (secureRandomProvider != null) {
                curve25519Provider.setRandomProvider(secureRandomProvider);
            }
            return curve25519Provider;
        } catch (ClassNotFoundException e) {
            throw new NoSuchProviderException(e);
        } catch (IllegalAccessException e2) {
            throw new NoSuchProviderException(e2);
        } catch (InstantiationException e3) {
            throw new NoSuchProviderException(e3);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static Curve25519Provider constructJ2meProvider(SecureRandomProvider secureRandomProvider) {
        return constructClass(J2ME, secureRandomProvider);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static Curve25519Provider constructJavaProvider(SecureRandomProvider secureRandomProvider) {
        return constructClass(JAVA, secureRandomProvider);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static Curve25519Provider constructNativeProvider(SecureRandomProvider secureRandomProvider) {
        return constructClass(NATIVE, secureRandomProvider);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static Curve25519Provider constructOpportunisticProvider(SecureRandomProvider secureRandomProvider) {
        return constructClass(BEST, secureRandomProvider);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static Curve25519 getInstance(String str) {
        return getInstance(str, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public byte[] calculateAgreement(byte[] bArr, byte[] bArr2) {
        if (bArr == null || bArr2 == null) {
            throw new IllegalArgumentException("Keys must not be null!");
        }
        if (bArr.length == 32 && bArr2.length == 32) {
            return this.provider.calculateAgreement(bArr2, bArr);
        }
        throw new IllegalArgumentException("Keys must be 32 bytes!");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public byte[] calculateSignature(byte[] bArr, byte[] bArr2) {
        if (bArr == null || bArr.length != 32) {
            throw new IllegalArgumentException("Invalid private key length!");
        }
        Curve25519Provider curve25519Provider = this.provider;
        return curve25519Provider.calculateSignature(curve25519Provider.getRandom(64), bArr, bArr2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public byte[] calculateVrfSignature(byte[] bArr, byte[] bArr2) {
        if (bArr == null || bArr.length != 32) {
            throw new IllegalArgumentException("Invalid private key!");
        }
        Curve25519Provider curve25519Provider = this.provider;
        return curve25519Provider.calculateVrfSignature(curve25519Provider.getRandom(64), bArr, bArr2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public Curve25519KeyPair generateKeyPair() {
        Curve25519Provider curve25519Provider = this.provider;
        byte[] bArrGeneratePrivateKey = curve25519Provider.generatePrivateKey();
        return new Curve25519KeyPair(curve25519Provider.generatePublicKey(bArrGeneratePrivateKey), bArrGeneratePrivateKey);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public boolean isNative() {
        return this.provider.isNative();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public boolean verifySignature(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        if (bArr == null || bArr.length != 32) {
            throw new IllegalArgumentException("Invalid public key!");
        }
        if (bArr2 == null || bArr3 == null || bArr3.length != 64) {
            return false;
        }
        return this.provider.verifySignature(bArr, bArr2, bArr3);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public byte[] verifyVrfSignature(byte[] bArr, byte[] bArr2, byte[] bArr3) throws VrfSignatureVerificationFailedException {
        if (bArr == null || bArr.length != 32) {
            throw new IllegalArgumentException("Invalid public key!");
        }
        if (bArr2 == null || bArr3 == null || bArr3.length != 96) {
            throw new VrfSignatureVerificationFailedException("Invalid message or signature format");
        }
        return this.provider.verifyVrfSignature(bArr, bArr2, bArr3);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static Curve25519 getInstance(String str, SecureRandomProvider secureRandomProvider) {
        if (NATIVE.equals(str)) {
            return new Curve25519(constructNativeProvider(secureRandomProvider));
        }
        if (JAVA.equals(str)) {
            return new Curve25519(constructJavaProvider(secureRandomProvider));
        }
        if (J2ME.equals(str)) {
            return new Curve25519(constructJ2meProvider(secureRandomProvider));
        }
        if (BEST.equals(str)) {
            return new Curve25519(constructOpportunisticProvider(secureRandomProvider));
        }
        throw new NoSuchProviderException(str);
    }
}
