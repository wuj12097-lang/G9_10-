/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package javaapplication17;

/**
 *
 * @author wuj12
 */
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

class ScoreRecord {
    private String name;
    private int score;
    private String status;

    public ScoreRecord(String name, int score, String status) {
        this.name = name;
        this.score = score;
        this.status = status;
    }

    public String getName() { return name; }
    public int getScore() { return score; }
    public String getStatus() { return status; }
}

public class TamkangDungeon {
    private static List<ScoreRecord> leaderboard = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);
    
    private static String playerName = "勇者"; 
    private static int hp = 80;
    private static int san = 60;
    private static int stage = 1; 

    public static void main(String[] args) {
        try {
            System.setOut(new java.io.PrintStream(System.out, true, "UTF-8"));
            scanner = new Scanner(System.in, "UTF-8");
        } catch (Exception e) {
        }

        leaderboard.add(new ScoreRecord("資工系鬼神", 9999, "滿分 Pass!"));
        leaderboard.add(new ScoreRecord("三天沒睡仔", 8450, "驚險 All Pass"));
        leaderboard.add(new ScoreRecord("報告戰士", 7120, "歐趴過關"));

        System.out.println("======================================================================");
        System.out.println("            歡迎來到《淡江期中地下城》文字冒險遊戲！                  ");
        System.out.println("======================================================================");
        System.out.print(" 請輸入你的玩家名稱 (例如: 大一新生): ");
        playerName = scanner.nextLine().trim();
        if (playerName.isEmpty()) {
            playerName = "無名學弟"; 
        }
        System.out.printf(">> 歡迎【%s】學弟/學妹進入地下城，祝你順利 All Pass！\n\n", playerName);

        while (stage <= 3) {
            switch (stage) {
                case 1:
                    runStage1();
                    break;
                case 2:
                    runStage2();
                    break;
                case 3:
                    runLeaderboard();
                    stage++; 
                    break;
            }
        }
    }

    private static void runStage1() {
        System.out.println("======================================================================");
        System.out.println("■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■");
        System.out.println("■     淡 江 期 中 地 下 城  v1.0 (Tamkang Midterm Dungeon)       ■");
        System.out.println("■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■■");
        System.out.println();
        System.out.printf("【玩家狀態】 玩家: %s | 體力值 HP: [████████░░] %d/100 | 精神值 SAN: [██████░░░░] %d/100\n", playerName, hp, san);
        System.out.println();
        System.out.println("[目前位置]：商館熬夜區（第一區）");
        System.out.println("[環境描述]：你醒來時，發現自己被困在期中考週。");
        System.out.println("            四周瀰漫著濃郁的咖啡味與絕望感，教授們正在走廊巡邏...");
        System.out.println();
        System.out.println("[四周動向]：");
        System.out.println(" 北 ->️ 有腳步聲 (未知區域)");
        System.out.println(" 東 ->️ 教授辦公室 (危險度高)");
        System.out.println(" 西 ->️ 逃跑路線 (安全區域)");
        System.out.println();
        System.out.println("請選擇行動選項：");
        System.out.println(" [1] 勇敢前進探索 (move)");
        System.out.println(" [2] 當場放棄逃跑 (escape)");
        System.out.print("請輸入選項數字 (1 或 2): ");
        
        String input = scanner.nextLine().trim();
        
        if (input.contains("1")) {
            System.out.println("\n>> 你勇敢地向前移動，觸發了遭遇戰！");
            stage = 2; 
        } else {
            System.out.println("\n💨 你退縮了！期中考週直接被 F 當掉！");
            System.out.println("【系統提示】逃跑者不予列入生存排行榜。遊戲結束。");
            System.exit(0); 
        }
    }

    private static void runStage2() {
        System.out.println("\n----------------------------------------------------------------------");
        System.out.println("戰鬥開始！你遭遇了怪物【PPT Goblin】！");
        System.out.println("----------------------------------------------------------------------");
        System.out.println("[玩家指令] > submit report");
        System.out.println();
        System.out.println(">>> 你使用了【交報告連擊】！");
        System.out.println("造成 PPT Goblin 28 點傷害！");
        System.out.println();
        System.out.println(">>> PPT Goblin 使用了【格式大跑版】進行反擊！");
        System.out.println("文字在螢幕上瞬間亂飛...");
        san -= 15; 
        System.out.printf("你的精神值 SAN -15！(當前剩餘: %d)\n", san);
        System.out.println("----------------------------------------------------------------------");
        System.out.printf("[目前狀態] 玩家 HP: %d | SAN: %d  ||  PPT Goblin HP: 12/40\n", hp, san);
        System.out.println("請選擇下一輪戰鬥行動：");
        System.out.println(" [1] 拼死熬夜爆肝讀書 (study)");
        System.out.println(" [2] 抱頭痛哭當場棄考 (escape)");
        System.out.print("請輸入選項數字 (1 或 2): ");
        
        String input = scanner.nextLine().trim();
        
        if (input.contains("1")) {
            System.out.println("\n你施展了爆發性的夜貓子潛能，成功擊敗了 PPT Goblin！");
            System.out.println(">> 你獲得了足夠的學分，前往查看最終生存排行榜...");
            stage = 3; 
        } else {
            System.out.println("\n你在戰鬥中崩潰棄考，慘遭二一！");
            System.out.println("【系統提示】未完賽者不予列入生存排行榜。遊戲結束。");
            System.exit(0);
        }
    }

    private static void runLeaderboard() {
        int finalScore = (hp * 5) + (san * 5);
        leaderboard.add(new ScoreRecord(playerName, finalScore, "歐趴過關"));
        
        Collections.sort(leaderboard, new Comparator<ScoreRecord>() {
            @Override
            public int compare(ScoreRecord s1, ScoreRecord s2) {
                return Integer.compare(s2.getScore(), s1.getScore());
            }
        });

        System.out.println("\n======================================================================");
        System.out.println(" === 淡江期中生存排行榜 (Top Survivors) ===");
        System.out.println("======================================================================");
        
        for (int i = 0; i < leaderboard.size(); i++) {
            ScoreRecord record = leaderboard.get(i);
            System.out.printf(" %d. %-10s \t 積分: %d \t (狀態: %s)\n", 
                    (i + 1), record.getName(), record.getScore(), record.getStatus());
        }
        
        System.out.println("----------------------------------------------------------------------");
        System.out.println("[系統提示] 資料已依積分進行降序排序完畢。");
        System.out.println("按任意鍵返回冒險畫面...");
    }
}