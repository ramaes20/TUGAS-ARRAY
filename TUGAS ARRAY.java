public class PendakianMahameru {

    // G = Jalur hijau
    // X = Jurang / blank
    // P = Pos
    // S = Start (P1)
    // F = Finish / Puncak

    static char[][] map = {
            {'F','X','X','X','X','X','X','X','X','G','G','G'},
            {'G','X','G','G','G','X','X','P','X','G','X','G'},
            {'G','X','X','X','G','P','G','G','G','G','X','G'},
            {'G','G','G','G','G','X','G','G','X','X','X','G'},
            {'G','G','X','G','G','X','P','X','X','X','X','G'},
            {'P','G','X','P','G','X','G','G','G','G','G','S'}
    };

    // posisi awal P1
    static int row = 5;
    static int col = 11;

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan tenaga awal:12 ");
        int tenaga = input.nextInt();
        input.nextLine();

        System.out.print("Masukkan jalur : P1 (Start) - F (Finish) dengan langkah L, R, U, D dan r untuk istirahat ");
        String jalur = input.nextLine();

        cekPendakian(tenaga, jalur);
    }

    public static void cekPendakian(int tenagaAwal, String jalur) {

        int tenaga = tenagaAwal;

        int r = row;
        int c = col;

        for (int i = 0; i < jalur.length(); i++) {

            char langkah = jalur.charAt(i);

            if (langkah == 'r') {

                if (map[r][c] == 'P') {
                    tenaga += 10;
                    continue;
                } else {
                    System.out.println(
                            "Mohon maaf, istirahat hanya diperbolehkan di Pos-pos yang tersedia"
                    );
                    return;
                }
            }

            tenaga--1;

            switch (langkah) {
                case 'L':
                    c--;
                    break;

                case 'R':
                    c++;
                    break;

                case 'U':
                    r--;
                    break;

                case 'D':
                    r++;
                    break;
            }

            if (r < 0 || r >= map.length || c < 0 || c >= map[0].length) {
                System.out.println("Anda keluar jalur pendakian");
                return;
            }

            if (map[r][c] == 'X') {
                System.out.println(
                        "Jalur anda salah, anda masuk ke jurang/blank "
                );
                return;
            }

            if (tenaga <= 0 && map[r][c] != 'F') {
                System.out.println(
                        "Jalur anda benar, tapi tenaga anda tidak akan kuat, " +
                        "coba jalur lain atau sempatkan istirahat terlebih dahulu"
                );
                return;
            }
        }

        if (map[r][c] == 'F') {
            System.out.println(
                    "Selamat Pendakian anda berhasil mencapai " +
                    "Puncak Mahameru, sisa tenaga anda " + tenaga
            );
        } else {
            System.out.println("Pendakian belum mencapai puncak");
        }
    }// Maaf pak kalau pengerjaan saya tidak sesuai karena saya mulai dari 0, jadi saya masih belajar dan mencoba untuk memahami
}  // Dikarenakan kesibukkan dengan pekerjaan jadi kurang fokus untuk belajar, tapi saya tetap berusaha untuk menyelesaikan tugas ini dengan sebaik mungkin, terima kasih atas pengertiannya pak.