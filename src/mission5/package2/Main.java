package mission5.package2;

import role.Lion;
import role.Role;
import role.Staff;

import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        MemberRepository memberRepository = selectRepository(scanner);
        MemberService memberService = new MemberService(memberRepository);

        while (true) {
            printMenu();
            System.out.print("선택: ");
            String input = scanner.nextLine().trim();

            switch (input) {
                case "1" -> registerMember(scanner, memberService);
                case "2" -> printAllMembers(memberService);
                case "3" -> searchByName(scanner, memberService);
                case "4" -> {
                    System.out.println("프로그램을 종료합니다.");
                    scanner.close();
                    return;
                }
                default -> System.out.println("올바른 번호를 입력해주세요.");
            }
        }
    }

    private static MemberRepository selectRepository(Scanner scanner) {
        while (true) {
            System.out.println("저장소를 선택하세요:");
            System.out.println("1. MemoryMemberRepository (실제 저장)");
            System.out.println("2. MockMemberRepository (더미 데이터)");
            System.out.print("선택: ");
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1" -> {
                    return new MemoryMemberRepository();
                }
                case "2" -> {
                    return new MockMemberRepository();
                }
                default -> System.out.println("올바른 번호를 입력해주세요.");
            }
        }
    }

    private static void printMenu() {
        System.out.println();
        System.out.println("===== 멋사 멤버 관리 시스템 (Step 2: DI 적용) =====");
        System.out.println("1. 멤버 등록");
        System.out.println("2. 전체 멤버 조회");
        System.out.println("3. 이름으로 검색");
        System.out.println("4. 종료");
    }

    private static void registerMember(Scanner scanner, MemberService memberService) {
        System.out.println();
        System.out.print("역할 선택 (1: 아기사자, 2: 운영진): ");
        String roleChoice = scanner.nextLine().trim();

        System.out.println();
        System.out.println("정보 입력");
        System.out.print("이름: ");
        String name = scanner.nextLine().trim();

        if (memberService.isDuplicateName(name)) {
            System.out.println("등록 실패: 이미 존재하는 이름입니다.");
            return;
        }

        System.out.print("전공: ");
        String major = scanner.nextLine().trim();
        System.out.print("기수: ");
        String generationInput = scanner.nextLine().trim();
        System.out.print("파트: ");
        String part = scanner.nextLine().trim();

        try {
            int generation = Integer.parseInt(generationInput);
            Role member = createMember(scanner, roleChoice, name, major, generation, part);

            if (member == null) {
                System.out.println("올바른 역할을 선택해주세요.");
                return;
            }

            if (memberService.register(member)) {
                System.out.println("등록 완료: " + name);
            } else {
                System.out.println("등록 실패: 이미 존재하는 이름입니다.");
            }
        } catch (NumberFormatException e) {
            System.out.println("등록 실패: 기수는 숫자로 입력해주세요.");
        }
    }

    private static Role createMember(Scanner scanner, String roleChoice, String name, String major, int generation, String part) {
        return switch (roleChoice) {
            case "1" -> {
                System.out.print("학번: ");
                String studentId = scanner.nextLine().trim();
                yield new Lion(name, major, generation, part, studentId);
            }
            case "2" -> {
                System.out.print("직책: ");
                String position = scanner.nextLine().trim();
                yield new Staff(name, major, generation, part, position);
            }
            default -> null;
        };
    }

    private static void printAllMembers(MemberService memberService) {
        System.out.println();
        System.out.println("===== 전체 멤버 조회 =====");
        List<Role> members = memberService.findAllMembers();

        if (members.isEmpty()) {
            System.out.println("등록된 멤버가 없습니다.");
            return;
        }

        for (Role member : members) {
            member.printInfo();
            System.out.println();
        }
        System.out.println("총 " + members.size() + "명");
    }

    private static void searchByName(Scanner scanner, MemberService memberService) {
        System.out.println();
        System.out.print("검색할 이름: ");
        String name = scanner.nextLine().trim();

        List<Role> results = memberService.searchByName(name);
        if (results.isEmpty()) {
            System.out.println(name + "에 해당하는 멤버가 없습니다.");
            return;
        }

        System.out.println();
        System.out.println("===== 검색 결과 =====");
        for (Role member : results) {
            member.printInfo();
            System.out.println();
        }
    }
}
