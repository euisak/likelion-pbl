package package2;

import role.Role;
import role.Lion;
import role.Staff;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Main {

    private static List<Role> members = new ArrayList<>();
    private static Map<String, List<Role>> partMap = new HashMap<>();

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            printMenu();
            System.out.print("선택: ");
            String input = sc.nextLine().trim();

            switch (input) {
                case "1" -> registerMember(sc);
                case "2" -> printAllMembers();
                case "3" -> searchByName(sc);
                case "4" -> filterByPart(sc);
                case "5" -> {
                    System.out.println("프로그램을 종료합니다.");
                    sc.close();
                    return;
                }
                default -> System.out.println("올바른 번호를 입력해주세요.\n");
            }
        }
    }

    private static void printMenu() {
        System.out.println();
        System.out.println("========== 🦁 멤버 관리 시스템 ==========");
        System.out.println("1.  멤버 등록");
        System.out.println("2.  전체 멤버 조회");
        System.out.println("3.  이름으로 검색");
        System.out.println("4.  파트별 조회");
        System.out.println("5.  종료");
    }

    private static void registerMember(Scanner sc) {
        System.out.println();
        System.out.println("— 📝 멤버 등록 —");
        System.out.print("역할 선택 (1: 아기사자, 2: 운영진): ");
        String roleChoice = sc.nextLine().trim();

        System.out.print("👤 이름: ");
        String name = sc.nextLine().trim();

        if (isDuplicate(name)) {
            System.out.println("❌ 등록 실패: 이미 존재하는 이름입니다.");
            return;
        }

        System.out.print("🎓 전공: ");
        String major = sc.nextLine().trim();

        System.out.print("🚀 기수: ");
        String genStr = sc.nextLine().trim();

        System.out.print("🖥 파트 (백엔드/프론트엔드/기획/디자인): ");
        String part = sc.nextLine().trim();

        try {
            int generation = Integer.parseInt(genStr);
            Role newMember = null;

            switch (roleChoice) {
                case "1" -> {
                    System.out.print("🪪 학번: ");
                    String studentId = sc.nextLine().trim();
                    newMember = new Lion(name, major, generation, part, studentId);
                    System.out.println("✅ 등록 완료: " + name);
                }
                case "2" -> {
                    System.out.print("⭐ 직책 (대표/부대표/파트장/멘토): ");
                    String position = sc.nextLine().trim();
                    newMember = new Staff(name, major, generation, part, position);
                    System.out.println("✅ 등록 완료: " + name);
                }
                default -> System.out.println("올바른 역할을 선택해주세요.");
            }

            if (newMember != null) {
                members.add(newMember);
                // Map에도 추가: 해당 파트 없으면 새 List 생성
                if (!partMap.containsKey(part)) {
                    partMap.put(part, new ArrayList<>());
                }
                partMap.get(part).add(newMember);
            }
        } catch (NumberFormatException e) {
            System.out.println("❌ 기수는 숫자여야 합니다.");
        }
    }

    private static boolean isDuplicate(String name) {
        for (Role member : members) {
            if (member.getName().equals(name)) return true;
        }
        return false;
    }

    private static void printAllMembers() {
        System.out.println();
        System.out.println("— 📋 전체 멤버 목록 —");

        if (members.isEmpty()) {
            System.out.println("등록된 멤버가 없습니다.");
            return;
        }

        for (int i = 0; i < members.size(); i++) {
            Role member = members.get(i);
            System.out.printf("%d.  [%s] %s - %d기%n",
                    i + 1,
                    member instanceof Lion ? "아기사자" : "운영진",
                    member.getName(),
                    member.getGeneration());
        }
        System.out.println("🏅 총 " + members.size() + "명");
    }

    private static void searchByName(Scanner sc) {
        System.out.println();
        System.out.println("— 🔍 이름으로 검색 —");
        System.out.print("검색할 이름: ");
        String keyword = sc.nextLine().trim();

        List<Role> results = new ArrayList<>();
        for (Role member : members) {
            if (member.getName().contains(keyword)) results.add(member);
        }

        if (results.isEmpty()) {
            System.out.println("'" + keyword + "' 에 해당하는 멤버가 없습니다.");
            return;
        }

        System.out.println();
        System.out.println("✨ [검색 결과]");
        for (Role member : results) {
            member.printInfo();
            System.out.println();
        }
    }

    private static void filterByPart(Scanner sc) {
        System.out.println();
        System.out.println("— 👥 파트별 조회 —");

        if (partMap.isEmpty()) {
            System.out.println("등록된 파트가 없습니다.");
            return;
        }

        System.out.println("📂 등록된 파트: " + partMap.keySet());
        System.out.print("조회할 파트: ");
        String targetPart = sc.nextLine().trim();

        if (!partMap.containsKey(targetPart)) {
            System.out.println("❌ '" + targetPart + "' 파트는 존재하지 않습니다.");
            return;
        }

        List<Role> partMembers = partMap.get(targetPart);
        System.out.println();
        System.out.println("✨ [" + targetPart + " 파트 멤버]");

        for (int i = 0; i < partMembers.size(); i++) {
            Role member = partMembers.get(i);
            System.out.printf("%d.  %s (%s) - %d기%n",
                    i + 1,
                    member.getName(),
                    member instanceof Lion ? "아기사자" : "운영진",
                    member.getGeneration());
        }
    }
}